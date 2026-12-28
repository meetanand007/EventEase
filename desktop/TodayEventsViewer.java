import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

/** Java 11 Swing companion for the authenticated EventEase today feed. */
public class TodayEventsViewer {
    private final JFrame frame = new JFrame("EventEase | Today");
    private final JTextField server = new JTextField("http://localhost:8080", 23);
    private final JTextField username = new JTextField("student", 12);
    private final JPasswordField password = new JPasswordField(14);
    private final JButton login = new JButton("Sign in");
    private final JButton refresh = new JButton("Refresh");
    private final JButton logout = new JButton("Sign out");
    private final JLabel status = new JLabel("Sign in to load today's published events.");
    private final DefaultTableModel table = new DefaultTableModel(new Object[]{"Code", "Event", "Start", "End"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final HttpClient client = HttpClient.newBuilder()
            .cookieHandler(new CookieManager(null, CookiePolicy.ACCEPT_ALL)).build();
    private String base;

    private void show() {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JPanel top = new JPanel(new GridLayout(0, 1, 6, 6));
        JLabel heading = new JLabel("EventEase · Today's events · " + LocalDate.now());
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 20f));
        top.add(heading);
        JPanel address = new JPanel(new FlowLayout(FlowLayout.LEFT));
        address.add(new JLabel("Server")); address.add(server); top.add(address);
        JPanel credentials = new JPanel(new FlowLayout(FlowLayout.LEFT));
        credentials.add(new JLabel("Username")); credentials.add(username);
        credentials.add(new JLabel("Password")); credentials.add(password);
        credentials.add(login); credentials.add(refresh); credentials.add(logout); top.add(credentials);
        root.add(top, BorderLayout.NORTH);
        root.add(new JScrollPane(new JTable(table)), BorderLayout.CENTER);
        root.add(status, BorderLayout.SOUTH);
        refresh.setEnabled(false); logout.setEnabled(false);
        login.addActionListener(e -> signIn()); refresh.addActionListener(e -> load());
        logout.addActionListener(e -> signOut());
        frame.setContentPane(root); frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(850, 420); frame.setLocationRelativeTo(null); frame.setVisible(true);
    }

    private static String json(String text) {
        StringBuilder out = new StringBuilder("\"");
        for (char c : text.toCharArray()) {
            if (c == '"' || c == 92) out.append((char) 92).append(c);
            else if (c < 32) out.append((char) 92).append('u').append(String.format("%04x", (int) c));
            else out.append(c);
        }
        return out.append('"').toString();
    }

    private HttpRequest.Builder request(String path) {
        return HttpRequest.newBuilder(URI.create(base + path));
    }

    private void signIn() {
        try {
            base = server.getText().trim().replaceAll("/+$", "");
            String body = "{\"username\":" + json(username.getText()) + ",\"password\":"
                    + json(new String(password.getPassword())) + "}";
            login.setEnabled(false);
            HttpRequest request = request("/api/auth/login").header("Content-Type", "application/json")
                    .header("X-Portal-Request", "1")
                    .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8)).build();
            client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).whenComplete((response, error) ->
                    SwingUtilities.invokeLater(() -> {
                        if (error != null || response.statusCode() != 200) {
                            status.setText("Sign-in failed. Check the server and credentials.");
                            login.setEnabled(true);
                        } else {
                            password.setText(""); server.setEnabled(false); username.setEnabled(false);
                            refresh.setEnabled(true); logout.setEnabled(true); load();
                        }
                    }));
        } catch (IllegalArgumentException ex) {
            login.setEnabled(true); status.setText("Enter a valid server URL.");
        }
    }

    private void load() {
        status.setText("Loading…");
        client.sendAsync(request("/api/event-feed/today.tsv").GET().build(),
                HttpResponse.BodyHandlers.ofString()).whenComplete((response, error) ->
                SwingUtilities.invokeLater(() -> {
                    table.setRowCount(0);
                    if (error != null || response.statusCode() != 200) {
                        status.setText("Could not load events. Sign in again if your session expired."); return;
                    }
                    response.body().lines().filter(line -> !line.isBlank())
                            .forEach(line -> table.addRow(line.split("\\t", -1)));
                    status.setText(table.getRowCount() + " published event(s) today.");
                }));
    }

    private void signOut() {
        HttpRequest request = request("/api/auth/logout").header("Content-Type", "application/json")
                .header("X-Portal-Request", "1").POST(HttpRequest.BodyPublishers.ofString("{}")).build();
        client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).whenComplete((response, error) ->
                SwingUtilities.invokeLater(() -> {
                    if (error != null || response.statusCode() != 200) {
                        status.setText("Sign-out failed. Check the server connection."); return;
                    }
                    table.setRowCount(0); server.setEnabled(true); username.setEnabled(true);
                    login.setEnabled(true); refresh.setEnabled(false); logout.setEnabled(false);
                    status.setText("Signed out.");
                }));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TodayEventsViewer().show());
    }
}
