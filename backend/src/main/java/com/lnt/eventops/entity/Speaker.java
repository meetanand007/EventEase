package com.lnt.eventops.entity;

import javax.persistence.*;
import javax.validation.constraints.*;

@Entity
@Table(name = "speaker")
public class Speaker {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "speaker_id") private Long speakerId;
    @NotBlank @Size(max = 120) @Column(name = "speaker_name", nullable = false) private String speakerName;
    @Size(max = 150) private String organisation;
    @Email @Size(max = 120) @Column(unique = true) private String email;
    @Size(max = 20) private String phone;
    @Size(max = 200) private String expertise;
    public Speaker() {}
    public Long getSpeakerId(){return speakerId;} public void setSpeakerId(Long v){speakerId=v;}
    public String getSpeakerName(){return speakerName;} public void setSpeakerName(String v){speakerName=v;}
    public String getOrganisation(){return organisation;} public void setOrganisation(String v){organisation=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getExpertise(){return expertise;} public void setExpertise(String v){expertise=v;}
}
