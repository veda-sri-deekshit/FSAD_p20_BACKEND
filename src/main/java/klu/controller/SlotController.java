package klu.controller;

import klu.model.Doctor;
import klu.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/slots")
@CrossOrigin(origins = "*")
public class SlotController {

    @Autowired
    private DoctorRepository doctorRepository;

    @GetMapping("/available")
    public ResponseEntity<?> getAvailableSlots(@RequestParam Long doctorId, @RequestParam String date) {
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);
        if (doctorOpt.isPresent()) {
            Doctor doctor = doctorOpt.get();
            // Convert the comma-separated string from the DB into a List
            String slotsStr = doctor.getAvailableSlots();
            List<String> slots = Arrays.asList(slotsStr.split(",\\s*"));
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "data", Map.of("availableSlots", slots)
            ));
        } else {
            return ResponseEntity.status(404).body(Map.of("success", false, "error", "Doctor not found"));
        }
    }
}
