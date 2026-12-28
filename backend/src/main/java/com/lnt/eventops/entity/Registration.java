package com.lnt.eventops.entity;

import javax.persistence.*;
import javax.validation.constraints.*;

@Entity
@Table(name = "registration")
public class Registration {
    public enum RegistrationStatus { ACTIVE, CANCELLED, WAITLIST }
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "registration_id") private Long registrationId;
    @NotNull @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false) private Event event;
    @NotBlank @Size(max = 120) @Column(name = "attendee_name", nullable = false) private String attendeeName;
    @Email @Size(max = 120) @Column(name = "attendee_email") private String attendeeEmail;
    @Size(max = 20) private String phone;
    @Column(name = "registration_date") private java.time.LocalDate registrationDate;
    @Enumerated(EnumType.STRING) @Column(name = "registration_status", nullable = false) private RegistrationStatus registrationStatus = RegistrationStatus.ACTIVE;
    @Size(max = 300) @Column(name = "session_selection") private String sessionSelection;
    public Registration() {}
    public Long getRegistrationId(){return registrationId;} public void setRegistrationId(Long v){registrationId=v;}
    public Event getEvent(){return event;} public void setEvent(Event v){event=v;}
    public String getAttendeeName(){return attendeeName;} public void setAttendeeName(String v){attendeeName=v;}
    public String getAttendeeEmail(){return attendeeEmail;} public void setAttendeeEmail(String v){attendeeEmail=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public java.time.LocalDate getRegistrationDate(){return registrationDate;} public void setRegistrationDate(java.time.LocalDate v){registrationDate=v;}
    public RegistrationStatus getRegistrationStatus(){return registrationStatus;} public void setRegistrationStatus(RegistrationStatus v){registrationStatus=v;}
    public String getSessionSelection(){return sessionSelection;} public void setSessionSelection(String v){sessionSelection=v;}
}
