package com.hospital.model;
import jakarta.persistence.*;
@Entity @Table(name="patients")
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long patientId;
 @Column(nullable=false) private String name;
 @Column(nullable=false) private Integer age;
 @Column(nullable=false) private String gender;
 @Column(nullable=false,length=10) private String phone;
 @Column(nullable=false,unique=true) private String email;
 @Column(nullable=false) private String password;
 public Patient() {}
 public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public Integer getAge(){return age;} public void setAge(Integer v){age=v;}
 public String getGender(){return gender;} public void setGender(String v){gender=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
}