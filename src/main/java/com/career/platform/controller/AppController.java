package com.career.platform.controller;

import com.career.platform.model.*;
import com.career.platform.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class AppController {

    @Autowired
    private CareerPathRepository careerPathRepo;

    @Autowired
    private CounselorRepository counselorRepo;

    @Autowired
    private ResourceRepository resourceRepo;

    @Autowired
    private SessionRepository sessionRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private NotificationRepository notificationRepo;

    // Career Paths
    @GetMapping("/careers")
    public List<CareerPath> getCareers() {
        return careerPathRepo.findAll();
    }

    @GetMapping("/careers/{id}")
    public CareerPath getCareer(@PathVariable Long id) {
        return careerPathRepo.findById(id).orElse(null);
    }

    // Counselors
    @GetMapping("/counselors")
    public List<Counselor> getCounselors() {
        return counselorRepo.findAll();
    }

    // Resources
    @GetMapping("/resources")
    public List<Resource> getResources() {
        return resourceRepo.findAll();
    }

    // Sessions
    @GetMapping("/sessions")
    public List<Session> getSessions() {
        return sessionRepo.findAll();
    }

    @PostMapping("/sessions")
    public Session bookSession(@RequestBody Session session) {
        return sessionRepo.save(session);
    }

    // Users
    @GetMapping("/users/{id}")
    public User getUser(@PathVariable Long id) {
        return userRepo.findById(id).orElse(null);
    }
    
    @PostMapping("/login")
    public User login(@RequestBody User loginData) {
        User user = userRepo.findByEmail(loginData.getEmail());
        if (user != null && user.getPassword().equals(loginData.getPassword())) {
            return user;
        }
        return null;
    }
}
