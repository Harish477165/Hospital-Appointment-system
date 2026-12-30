package com.hospital.controller;
import com.hospital.model.Doctor; import com.hospital.repository.DoctorRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/doctors")
public class DoctorController {
 private final DoctorRepository doctors;
 public DoctorController(DoctorRepository d){doctors=d;}
 @GetMapping public List<Doctor> all(){return doctors.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Doctor> get(@PathVariable Long id){return doctors.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PostMapping public ResponseEntity<?> add(@RequestBody Doctor d){
  if(d.getName()==null||d.getName().isBlank()||d.getSpecialization()==null||d.getConsultationFee()==null)return ResponseEntity.badRequest().body(Map.of("message","Doctor name, specialization and fee are required."));
  if(d.getExperience()==null)d.setExperience(0);if(d.getAvailable()==null)d.setAvailable(true);
  return ResponseEntity.status(201).body(doctors.save(d));
 }
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Doctor input){return doctors.findById(id).map(d->{d.setName(input.getName());d.setSpecialization(input.getSpecialization());d.setExperience(input.getExperience());d.setConsultationFee(input.getConsultationFee());d.setAvailable(input.getAvailable());return ResponseEntity.ok(doctors.save(d));}).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){if(!doctors.existsById(id))return ResponseEntity.notFound().build();doctors.deleteById(id);return ResponseEntity.noContent().build();}
}