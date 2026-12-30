package com.hospital.controller;
import com.hospital.model.*; import com.hospital.repository.*;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import java.time.*; import java.time.format.DateTimeParseException; import java.util.*;
import org.springframework.dao.DataIntegrityViolationException;
@RestController @RequestMapping("/api/appointments")
public class AppointmentController {
 private final AppointmentRepository appointments; private final PatientRepository patients; private final DoctorRepository doctors;
 public AppointmentController(AppointmentRepository a,PatientRepository p,DoctorRepository d){appointments=a;patients=p;doctors=d;}
 public record BookingRequest(Long patientId,Long doctorId,LocalDate appointmentDate,LocalTime appointmentTime){}
 public record AppointmentView(Long appointmentId,String doctorName,LocalDate appointmentDate,LocalTime appointmentTime,String status){}
 @PostMapping public ResponseEntity<?> book(@RequestBody BookingRequest req){
  if(req.patientId()==null||req.doctorId()==null||req.appointmentDate()==null||req.appointmentTime()==null)return ResponseEntity.badRequest().body(Map.of("message","All appointment fields are required."));
  if(req.appointmentDate().isBefore(LocalDate.now()))return ResponseEntity.badRequest().body(Map.of("message","Past dates cannot be booked."));
  Optional<Patient> p=patients.findById(req.patientId());Optional<Doctor>d=doctors.findById(req.doctorId());
  if(p.isEmpty())return ResponseEntity.badRequest().body(Map.of("message","Patient not found."));
  if(d.isEmpty())return ResponseEntity.badRequest().body(Map.of("message","Doctor not found."));
  if(!Boolean.TRUE.equals(d.get().getAvailable()))return ResponseEntity.badRequest().body(Map.of("message","Doctor is currently unavailable."));
  if(appointments.existsByDoctorDoctorIdAndAppointmentDateAndAppointmentTimeAndStatus(req.doctorId(),req.appointmentDate(),req.appointmentTime(),"BOOKED"))return ResponseEntity.status(409).body(Map.of("message","That doctor already has an appointment at this time."));
  Appointment a=new Appointment();a.setPatient(p.get());a.setDoctor(d.get());a.setAppointmentDate(req.appointmentDate());a.setAppointmentTime(req.appointmentTime());a.setStatus("BOOKED");
  try{Appointment saved=appointments.save(a);return ResponseEntity.status(201).body(Map.of("appointmentId",saved.getAppointmentId(),"status",saved.getStatus()));}
  catch(DataIntegrityViolationException ex){return ResponseEntity.status(409).body(Map.of("message","That time slot is already booked."));}
 }
 @GetMapping public List<AppointmentView> all(){return appointments.findAll().stream().map(this::view).toList();}
 @GetMapping("/patient/{patientId}") public List<AppointmentView> byPatient(@PathVariable Long patientId){return appointments.findByPatientPatientIdOrderByAppointmentDateDesc(patientId).stream().map(this::view).toList();}
 @PutMapping("/{id}/cancel") public ResponseEntity<?> cancel(@PathVariable Long id,@RequestParam Long patientId){
  Optional<Appointment> found=appointments.findById(id);if(found.isEmpty())return ResponseEntity.notFound().build();
  Appointment a=found.get();if(!a.getPatient().getPatientId().equals(patientId))return ResponseEntity.status(403).body(Map.of("message","You can cancel only your own appointment."));
  if("CANCELLED".equals(a.getStatus()))return ResponseEntity.badRequest().body(Map.of("message","Appointment is already cancelled."));
  a.setStatus("CANCELLED");appointments.save(a);return ResponseEntity.ok(Map.of("message","Appointment cancelled."));
 }
 private AppointmentView view(Appointment a){return new AppointmentView(a.getAppointmentId(),a.getDoctor().getName(),a.getAppointmentDate(),a.getAppointmentTime(),a.getStatus());}
}