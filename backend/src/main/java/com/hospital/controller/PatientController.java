package com.hospital.controller;
import com.hospital.model.Patient; import com.hospital.repository.PatientRepository;
import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/patients")
public class PatientController {
 private final PatientRepository patients; private final PasswordEncoder encoder;
 public PatientController(PatientRepository p,PasswordEncoder e){patients=p;encoder=e;}
 @PostMapping("/register") public ResponseEntity<?> register(@RequestBody Patient p){
  if(p.getName()==null||p.getName().isBlank()||p.getAge()==null||p.getAge()<1||p.getAge()>120||p.getEmail()==null||p.getPassword()==null||p.getPassword().length()<8||p.getPhone()==null||!p.getPhone().matches("\\d{10}"))
   return ResponseEntity.badRequest().body(Map.of("message","Enter valid details. Password must contain at least 8 characters and phone must have 10 digits."));
  if(patients.findByEmail(p.getEmail()).isPresent())return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message","Email is already registered."));
  p.setPassword(encoder.encode(p.getPassword())); Patient saved=patients.save(p);
  return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("patientId",saved.getPatientId(),"name",saved.getName(),"message","Patient registered."));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> body){
  Optional<Patient> found=patients.findByEmail(body.getOrDefault("email",""));
  if(found.isEmpty()||!encoder.matches(body.getOrDefault("password",""),found.get().getPassword()))return ResponseEntity.status(401).body(Map.of("message","Invalid email or password."));
  Patient p=found.get();return ResponseEntity.ok(Map.of("patientId",p.getPatientId(),"name",p.getName()));
 }
 @GetMapping("/{id}") public ResponseEntity<?> get(@PathVariable Long id){return patients.findById(id).<ResponseEntity<?>>map(p->ResponseEntity.ok(Map.of("patientId",p.getPatientId(),"name",p.getName(),"age",p.getAge(),"gender",p.getGender(),"phone",p.getPhone(),"email",p.getEmail()))).orElse(ResponseEntity.notFound().build());}
}