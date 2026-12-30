package com.hospital.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="doctors")
public class Doctor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long doctorId;
 @Column(nullable=false) private String name;
 @Column(nullable=false) private String specialization;
 private Integer experience;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal consultationFee;
 private Boolean available=true;
 public Doctor() {}
 public Long getDoctorId(){return doctorId;} public void setDoctorId(Long v){doctorId=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getSpecialization(){return specialization;} public void setSpecialization(String v){specialization=v;}
 public Integer getExperience(){return experience;} public void setExperience(Integer v){experience=v;}
 public BigDecimal getConsultationFee(){return consultationFee;} public void setConsultationFee(BigDecimal v){consultationFee=v;}
 public Boolean getAvailable(){return available;} public void setAvailable(Boolean v){available=v;}
}