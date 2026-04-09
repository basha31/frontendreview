package com.career.platform.config;

import com.career.platform.model.*;
import com.career.platform.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(CareerPathRepository careerPathRepo,
                                   CounselorRepository counselorRepo,
                                   ResourceRepository resourceRepo,
                                   UserRepository userRepo,
                                   SessionRepository sessionRepo) {
        return args -> {
            // Seed Career Paths
            careerPathRepo.save(new CareerPath(null, "Software Engineering", "Technology", "💻", "#00D4FF", 
                "Build applications, systems, and software solutions that power the digital world.", 
                "$120,000", "25%", "Bachelor's in CS or related field", "Very High",
                Arrays.asList("Programming", "Problem Solving", "System Design", "Algorithms"),
                Arrays.asList("Google", "Microsoft", "Amazon", "Meta"),
                Arrays.asList("Learn fundamentals", "Build projects", "Internships", "Full-time role")));

            careerPathRepo.save(new CareerPath(null, "Data Science", "Technology", "📊", "#FF6B6B", 
                "Extract insights from complex datasets to drive business decisions.", 
                "$115,000", "28%", "Bachelor's in Math, CS, or Statistics", "Very High",
                Arrays.asList("Python/R", "Statistics", "Machine Learning", "Data Visualization"),
                Arrays.asList("Netflix", "Airbnb", "Spotify", "LinkedIn"),
                Arrays.asList("Statistics & Math", "Programming", "ML Basics", "Real Projects")));

            // Seed Counselors
            counselorRepo.save(new Counselor(null, "Dr. Sarah Chen", "SC", "Technology Careers", "12 years", 4.9, 234, "Mon, Wed, Fri",
                "Former Google engineer turned career counselor. Helps students navigate tech career paths.",
                Arrays.asList("Software Engineering", "Data Science", "Product Management"), "$80/hr", "Tomorrow", "#00D4FF"));

            // Seed Resources
            resourceRepo.save(new Resource(null, "Resume Writing Masterclass", "Video Course", "🎬", "2.5 hours", "Beginner", "Job Search",
                "Learn to craft a resume that stands out and gets you interviews.", 12430, 4.8));

            // Seed User
            userRepo.save(new User(null, "Emma Wilson", "emma@example.com", "password", "USER", Arrays.asList(1L)));
            userRepo.save(new User(null, "Admin User", "admin@career.com", "admin123", "ADMIN", Arrays.asList()));

            // Seed Sessions
            sessionRepo.save(new Session(null, "Emma Wilson", "Dr. Sarah Chen", "2024-02-15", "10:00 AM", "completed", "Tech Career Path"));
        };
    }
}
