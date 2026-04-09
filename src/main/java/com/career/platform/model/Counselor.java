package com.career.platform.model;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@NoArgsConstructor
public class Counselor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String avatar;
    private String specialty;
    private String experience;
    private Double rating;
    private Integer reviews;
    private String availability;
    
    @Column(length = 1000)
    private String bio;
    
    @ElementCollection
    private List<String> expertise;
    
    private String sessionPrice;
    private String nextAvailable;
    private String color;

    public Counselor(Long id, String name, String avatar, String specialty, String experience, Double rating, Integer reviews, String availability, String bio, List<String> expertise, String sessionPrice, String nextAvailable, String color) {
        this.id = id;
        this.name = name;
        this.avatar = avatar;
        this.specialty = specialty;
        this.experience = experience;
        this.rating = rating;
        this.reviews = reviews;
        this.availability = availability;
        this.bio = bio;
        this.expertise = expertise;
        this.sessionPrice = sessionPrice;
        this.nextAvailable = nextAvailable;
        this.color = color;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public Integer getReviews() { return reviews; }
    public void setReviews(Integer reviews) { this.reviews = reviews; }
    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public List<String> getExpertise() { return expertise; }
    public void setExpertise(List<String> expertise) { this.expertise = expertise; }
    public String getSessionPrice() { return sessionPrice; }
    public void setSessionPrice(String sessionPrice) { this.sessionPrice = sessionPrice; }
    public String getNextAvailable() { return nextAvailable; }
    public void setNextAvailable(String nextAvailable) { this.nextAvailable = nextAvailable; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
}
