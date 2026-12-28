package com.lnt.eventops.repository;
import com.lnt.eventops.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface SessionRepository extends JpaRepository<Session,Long> {
 List<Session> findByEvent_EventIdOrderByStartDateTimeAsc(Long eventId);
 List<Session> findByVenue_VenueIdOrderByStartDateTimeAsc(Long venueId);
 List<Session> findBySpeaker_SpeakerIdOrderByStartDateTimeAsc(Long speakerId);
 @Query("SELECT s FROM Session s WHERE s.venue.venueId = :venueId AND s.sessionId <> :ignoreId AND s.startDateTime < :endDateTime AND s.endDateTime > :startDateTime")
 List<Session> findOverlappingForVenue(@Param("venueId") Long venueId,@Param("ignoreId") Long ignoreId,@Param("startDateTime") LocalDateTime start,@Param("endDateTime") LocalDateTime end);
 @Query("SELECT s FROM Session s WHERE s.speaker.speakerId = :speakerId AND s.sessionId <> :ignoreId AND s.startDateTime < :endDateTime AND s.endDateTime > :startDateTime")
 List<Session> findOverlappingForSpeaker(@Param("speakerId") Long speakerId,@Param("ignoreId") Long ignoreId,@Param("startDateTime") LocalDateTime start,@Param("endDateTime") LocalDateTime end);
 long countByEvent_EventId(Long eventId); long countByVenue_VenueId(Long venueId); long countBySpeaker_SpeakerId(Long speakerId);
}
