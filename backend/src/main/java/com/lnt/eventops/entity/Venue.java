package com.lnt.eventops.entity;

import javax.persistence.*;
import javax.validation.constraints.*;

@Entity
@Table(name = "venue")
public class Venue {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "venue_id") private Long venueId;
    @NotBlank @Size(max = 20) @Column(name = "venue_code", unique = true, nullable = false) private String venueCode;
    @NotBlank @Size(max = 120) @Column(name = "venue_name", nullable = false) private String venueName;
    @Size(max = 200) private String address;
    @Size(max = 80) private String city;
    @NotNull @Min(1) @Column(nullable = false) private Integer capacity;
    @Size(max = 300) private String facilities;
    public Venue() {}
    public Venue(String code,String name,String address,String city,Integer capacity,String facilities){this.venueCode=code;this.venueName=name;this.address=address;this.city=city;this.capacity=capacity;this.facilities=facilities;}
    public Long getVenueId(){return venueId;} public void setVenueId(Long v){venueId=v;}
    public String getVenueCode(){return venueCode;} public void setVenueCode(String v){venueCode=v;}
    public String getVenueName(){return venueName;} public void setVenueName(String v){venueName=v;}
    public String getAddress(){return address;} public void setAddress(String v){address=v;}
    public String getCity(){return city;} public void setCity(String v){city=v;}
    public Integer getCapacity(){return capacity;} public void setCapacity(Integer v){capacity=v;}
    public String getFacilities(){return facilities;} public void setFacilities(String v){facilities=v;}
}
