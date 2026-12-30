package com.hospital.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity @Table(name="appointments", uniqueConstraints=@UniqueConstraint(columnNames={"doctor_id","appointment_date","appointment_time"}))
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long appointmentId;
 @ManyToOne(optional=false) @JoinColumn(name="patient_id") private Patient patient;
 @ManyToOne(optional=false) @JoinColumn(name="doctor_id") private Doctor doctor;
 @Column(name="appointment_date",nullable=false) private LocalDate appointmentDate;
 @Column(name="appointment_time",nullable=false) private LocalTime appointmentTime;
 @Column(nullable=false) private String status="BOOKED";
 public Appointment() {}
 public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;}
 public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
 public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
 public LocalDate getAppointmentDate(){return appointmentDate;} public void setAppointmentDate(LocalDate v){appointmentDate=v;}
 public LocalTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalTime v){appointmentTime=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}