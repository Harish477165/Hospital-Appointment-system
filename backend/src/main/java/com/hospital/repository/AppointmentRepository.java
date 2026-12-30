package com.hospital.repository;
import com.hospital.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate; import java.time.LocalTime; import java.util.List;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
 List<Appointment> findByPatientPatientIdOrderByAppointmentDateDesc(Long patientId);
 boolean existsByDoctorDoctorIdAndAppointmentDateAndAppointmentTimeAndStatus(Long doctorId,LocalDate date,LocalTime time,String status);
}