package klu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@CrossOrigin(origins = "*")
public class RootController {
    
    @GetMapping("/api/status")
    public String welcome() {
        return "Backend API is fully operational!";
    }
}
