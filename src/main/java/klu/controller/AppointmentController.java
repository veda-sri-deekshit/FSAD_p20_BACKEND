package klu.controller;

import klu.model.Appointment;
import klu.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Arrays;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private klu.repository.DoctorRepository doctorRepository;

    @PostMapping("/appointments")
    public ResponseEntity<?> book(@RequestBody Appointment appt) {
        appt.setStatus("pending");
        appointmentRepository.save(appt);
        System.out.println("✅ BOOKING SUCCESS: Saved appointment for patient " + appt.getPatientName() + " with Doctor ID " + appt.getDoctorId());
        return ResponseEntity.ok(Map.of("success", true, "appointment", appt));
    }

    @GetMapping("/appointments")
    public ResponseEntity<?> get(@RequestParam(required = false) String email) {
        if (email == null) {
            return ResponseEntity.ok(Map.of("success", true, "appointments", List.of()));
        }
        List<Appointment> list = appointmentRepository.findByPatientEmail(email);
        return ResponseEntity.ok(Map.of("success", true, "appointments", list));
    }

    @GetMapping("/doctor/appointments")
    public ResponseEntity<?> getForDoctor(@RequestParam String doctorEmail) {
        klu.model.Doctor doctor = doctorRepository.findByEmail(doctorEmail);
        if (doctor == null) {
            System.out.println("❌ DOCTOR NOT FOUND: " + doctorEmail);
            return ResponseEntity.ok(Map.of("success", true, "data", List.of()));
        }
        System.out.println("🔍 SEARCHING: Looking for appointments for Doctor " + doctor.getName() + " (ID: " + doctor.getId() + ")");
        List<Appointment> list = appointmentRepository.findByDoctorId(doctor.getId());
        System.out.println("📊 FOUND: " + list.size() + " appointments.");
        return ResponseEntity.ok(Map.of("success", true, "data", list));
    }
    @GetMapping("/appointments/available-slots")
    public ResponseEntity<?> getAvailableSlots(@RequestParam Long doctorId, @RequestParam String date) {
        System.out.println("📅 FETCHING SLOTS: Doctor ID " + doctorId + " for Date " + date);
        
        Optional<klu.model.Doctor> doctorOpt = doctorRepository.findById(doctorId);
        List<String> slots;
        
        if (doctorOpt.isPresent() && doctorOpt.get().getAvailableSlots() != null && !doctorOpt.get().getAvailableSlots().isEmpty()) {
            slots = Arrays.asList(doctorOpt.get().getAvailableSlots().split(",\\s*"));
        } else {
            // Default slots as requested
            slots = Arrays.asList("09:00 AM", "10:00 AM", "11:00 AM", "02:00 PM", "04:00 PM");
        }
        
        return ResponseEntity.ok(slots);
    }
}
