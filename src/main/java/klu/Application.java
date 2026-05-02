package klu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import klu.model.User;
import klu.model.Doctor;
import klu.repository.UserRepository;
import klu.repository.DoctorRepository;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public CommandLineRunner runner(UserRepository userRepository, DoctorRepository doctorRepository) {
        return args -> {
            // 1. CLEANUP: Delete old doctor records that don't have emails
            doctorRepository.findAll().forEach(d -> {
                if (d.getEmail() == null || d.getEmail().isEmpty()) {
                    doctorRepository.delete(d);
                }
            });

            // 2. Ensure Patient test user
            User testUser = userRepository.findByEmail("test@test.com");
            if (testUser == null) testUser = new User();
            testUser.setEmail("test@test.com");
            testUser.setPassword("test");
            testUser.setRole("patient");
            userRepository.save(testUser);
            
            // Helper to seed a doctor + user
            seedDoctor(userRepository, doctorRepository, "Sarah Wilson", "sarah@test.com", "Cardiologist");
            seedDoctor(userRepository, doctorRepository, "James Miller", "james@test.com", "Pediatrician");
            seedDoctor(userRepository, doctorRepository, "Michael Chen", "michael@test.com", "General Physician");
            
            System.out.println("✅ All Test Accounts Ready: Sarah, James, and Michael.");
        };
    }

    private void seedDoctor(UserRepository uRepo, DoctorRepository dRepo, String name, String email, String spec) {
        if (uRepo.findByEmail(email) == null) {
            User u = new User();
            u.setEmail(email);
            u.setPassword("test");
            u.setRole("doctor");
            uRepo.save(u);
        }
        
        Doctor d = dRepo.findByEmail(email);
        if (d == null) d = new Doctor();
        d.setName("Dr. " + name);
        d.setEmail(email);
        d.setSpecialty(spec);
        d.setAvailable(true);
        d.setAvailableSlots("09:00 AM, 11:00 AM, 02:00 PM");
        dRepo.save(d);
    }
}
