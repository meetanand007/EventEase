package com.lnt.eventops.entity;

import javax.persistence.*;
import javax.validation.constraints.*;

@Entity
@Table(name = "event")
public class Event {
    public enum EventStatus { DRAFT, PUBLISHED, ONGOING, COMPLETED, CANCELLED }
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "event_id") private Long eventId;
    @NotBlank @Size(max = 20) @Column(name = "event_code", unique = true, nullable = false) private String eventCode;
    @NotBlank @Size(max = 150) @Column(name = "event_name", nullable = false) private String eventName;
    @Size(max = 60) @Column(name = "event_type") private String eventType;
    @NotNull @Column(name = "start_date", nullable = false) private java.time.LocalDate startDate;
    @NotNull @Column(name = "end_date", nullable = false) private java.time.LocalDate endDate;
    @Size(max = 500) private String description;
    @Enumerated(EnumType.STRING) @Column(name = "event_status", nullable = false) private EventStatus eventStatus = EventStatus.DRAFT;
    @NotNull @Min(1) @Column(name = "event_capacity", nullable = false) private Integer eventCapacity;
    public Event() {}
    public Long getEventId(){return eventId;} public void setEventId(Long v){eventId=v;}
    public String getEventCode(){return eventCode;} public void setEventCode(String v){eventCode=v;}
    public String getEventName(){return eventName;} public void setEventName(String v){eventName=v;}
    public String getEventType(){return eventType;} public void setEventType(String v){eventType=v;}
    public java.time.LocalDate getStartDate(){return startDate;} public void setStartDate(java.time.LocalDate v){startDate=v;}
    public java.time.LocalDate getEndDate(){return endDate;} public void setEndDate(java.time.LocalDate v){endDate=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public EventStatus getEventStatus(){return eventStatus;} public void setEventStatus(EventStatus v){eventStatus=v;}
    public Integer getEventCapacity(){return eventCapacity;} public void setEventCapacity(Integer v){eventCapacity=v;}
}
