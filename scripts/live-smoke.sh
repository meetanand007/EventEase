#!/usr/bin/env bash
set -Eeuo pipefail

BASE_URL="${LIVE_BASE_URL:-https://eventease-o4eo.onrender.com}"
BASE_URL="${BASE_URL%/}"
FAILURES=0

pass() { printf 'PASS  %s\n' "$1"; }
fail() { printf 'FAIL  %s\n' "$1"; FAILURES=$((FAILURES + 1)); }

request_status() {
  local method="$1" path="$2" body="${3:-}" header="${4:-}"
  local args=(-sS --max-time 30 -o /tmp/eventease-smoke-response -w '%{http_code}' -X "$method")
  if [[ -n "$body" ]]; then args+=(-H 'Content-Type: application/json' --data "$body"); fi
  if [[ -n "$header" ]]; then args+=(-H "$header"); fi
  curl "${args[@]}" "$BASE_URL$path"
}

echo "EventEase live smoke test: $BASE_URL"

# Render's free instance may need time to wake. Retry only the homepage.
HOME_STATUS=""
for attempt in {1..8}; do
  HOME_STATUS="$(curl -sS --max-time 30 -o /tmp/eventease-home -w '%{http_code}' "$BASE_URL/" 2>/dev/null || true)"
  [[ "$HOME_STATUS" == "200" ]] && break
  echo "Waiting for service to wake (attempt $attempt/8; HTTP ${HOME_STATUS:-no response})..."
  sleep 15
done

if [[ "$HOME_STATUS" == "200" ]] && [[ -s /tmp/eventease-home ]]; then
  pass "homepage returns HTTP 200 with a non-empty document"
else
  fail "homepage expected HTTP 200 with a non-empty document (got ${HOME_STATUS:-no response})"
fi

for route in /login /dashboard /events /venues /speakers /sessions /registrations /my-events; do
  status="$(curl -sS --max-time 30 -o /dev/null -w '%{http_code}' "$BASE_URL$route" || true)"
  if [[ "$status" == "200" ]]; then pass "SPA route $route returns HTTP 200"; else fail "SPA route $route expected HTTP 200 (got ${status:-no response})"; fi
done

# Unauthenticated reads must be blocked by the application access filter.
status="$(request_status GET /api/auth/session || true)"
if [[ "$status" == "401" ]]; then pass "unauthenticated session request is rejected (401)"; else fail "session endpoint expected 401 without a session (got ${status:-no response})"; fi

# A deliberately invalid login checks that the auth controller responds without
# needing or exposing real account credentials.
status="$(request_status POST /api/auth/login '{"username":"__eventease_smoke_invalid__","password":"invalid-smoke-password"}' 'X-Portal-Request: 1' || true)"
if [[ "$status" == "401" ]]; then pass "invalid credentials are rejected (401)"; else fail "invalid login expected 401 (got ${status:-no response})"; fi

# A state-changing request without the anti-CSRF/request marker must be blocked
# before it can reach a controller or mutate data.
status="$(request_status POST /api/events '{}' || true)"
if [[ "$status" == "403" ]]; then pass "state-changing request without portal header is blocked (403)"; else fail "missing portal request header expected 403 (got ${status:-no response})"; fi

if (( FAILURES > 0 )); then
  echo "$FAILURES smoke check(s) failed."
  exit 1
fi

echo "All EventEase live smoke checks passed."
