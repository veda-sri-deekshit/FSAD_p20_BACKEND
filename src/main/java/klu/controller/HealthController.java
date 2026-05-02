package klu.controller;

import klu.model.HealthRecord;
import klu.model.Appointment;
import klu.repository.HealthRecordRepository;
import klu.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
@CrossOrigin(origins = "*")
public class HealthController {

    @Autowired
    private HealthRecordRepository healthRecordRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @PostMapping("/medical-record")
    public ResponseEntity<?> update(@RequestBody Map<String, Object> request) {
        String email = (String) request.get("patientEmail");
        Map<String, Object> info = (Map<String, Object>) request.get("medicalInfo");

        HealthRecord record = healthRecordRepository.findByPatientEmail(email)
                .orElse(new HealthRecord());
        
        record.setPatientEmail(email);
        if (info != null) {
            record.setBloodPressure((String) info.get("bloodPressure"));
            record.setBloodSugar(String.valueOf(info.get("bloodSugar")));
            record.setTemperature(String.valueOf(info.get("temperature")));
            record.setWeight(String.valueOf(info.get("weight")));
            record.setHeight(String.valueOf(info.get("height")));
            record.setNotes((String) info.get("notes"));
        }
        record.setRecordedAt(LocalDateTime.now());

        healthRecordRepository.save(record);
        return ResponseEntity.ok(Map.of("success", true, "record", record));
    }

    @GetMapping("/health-dashboard")
    public ResponseEntity<?> getHealthDashboard(@RequestParam String email) {
        Map<String, Object> dashboardData = new HashMap<>();
        
        // Load actual appointments from DB
        List<Appointment> appointments = appointmentRepository.findByPatientEmail(email);
        dashboardData.put("appointments", appointments != null ? appointments : new ArrayList<>());
        
        // Load medical info from records
        HealthRecord record = healthRecordRepository.findByPatientEmail(email).orElse(null);
        Map<String, Object> medicalInfo = new HashMap<>();
        if (record != null) {
            medicalInfo.put("bloodPressure", record.getBloodPressure());
            medicalInfo.put("bloodSugar", record.getBloodSugar());
            medicalInfo.put("temperature", record.getTemperature());
            medicalInfo.put("weight", record.getWeight());
            medicalInfo.put("height", record.getHeight());
            medicalInfo.put("notes", record.getNotes());
        }
        dashboardData.put("medicalInfo", medicalInfo);
        
        // Add prescriptions placeholder
        dashboardData.put("prescriptions", new ArrayList<>());

        return ResponseEntity.ok(Map.of("success", true, "data", dashboardData));
    }
}
