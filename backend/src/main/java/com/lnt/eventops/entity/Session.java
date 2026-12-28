package com.lnt.eventops.entity;

import javax.persistence.*;
import javax.validation.constraints.*;

@Entity
@Table(name = "session")
public class Session {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "session_id") private Long sessionId;
    @NotNull @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false) private Event event;
    @NotNull @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "venue_id", nullable = false) private Venue venue;
    @NotNull @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "speaker_id", nullable = false) private Speaker speaker;
    @NotBlank @Size(max = 150) @Column(name = "session_title", nullable = false) private String sessionTitle;
    @NotNull @Column(name = "start_date_time", nullable = false) private java.time.LocalDateTime startDateTime;
    @NotNull @Column(name = "end_date_time", nullable = false) private java.time.LocalDateTime endDateTime;
    @NotNull @Min(1) @Column(name = "session_capacity", nullable = false) private Integer sessionCapacity;
    public Session() {}
    public Long getSessionId(){return sessionId;} public void setSessionId(Long v){sessionId=v;}
    public Event getEvent(){return event;} public void setEvent(Event v){event=v;}
    public Venue getVenue(){return venue;} public void setVenue(Venue v){venue=v;}
    public Speaker getSpeaker(){return speaker;} public void setSpeaker(Speaker v){speaker=v;}
    public String getSessionTitle(){return sessionTitle;} public void setSessionTitle(String v){sessionTitle=v;}
    public java.time.LocalDateTime getStartDateTime(){return startDateTime;} public void setStartDateTime(java.time.LocalDateTime v){startDateTime=v;}
    public java.time.LocalDateTime getEndDateTime(){return endDateTime;} public void setEndDateTime(java.time.LocalDateTime v){endDateTime=v;}
    public Integer getSessionCapacity(){return sessionCapacity;} public void setSessionCapacity(Integer v){sessionCapacity=v;}
}
