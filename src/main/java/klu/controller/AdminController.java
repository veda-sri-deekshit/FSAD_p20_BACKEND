package klu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class AdminController {

    @GetMapping("/api/admin/stats")
    public ResponseEntity<?> getStats() {
        return ResponseEntity.ok(Map.of(
            "success", true,
            "data", Map.of("totalUsers", 1) // Match frontend expectation
        ));
    }

    @GetMapping("/admin")
    public ResponseEntity<?> adminCheck() {
        return ResponseEntity.ok("Admin Dashboard is reachable");
    }
}
