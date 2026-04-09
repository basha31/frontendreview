package com.career.platform.model;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Resource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String type;
    private String icon;
    private String duration;
    private String level;
    private String category;
    
    @Column(length = 1000)
    private String description;
    
    private Integer enrolled;
    private Double rating;

    public Resource(Long id, String title, String type, String icon, String duration, String level, String category, String description, Integer enrolled, Double rating) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.icon = icon;
        this.duration = duration;
        this.level = level;
        this.category = category;
        this.description = description;
        this.enrolled = enrolled;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getEnrolled() { return enrolled; }
    public void setEnrolled(Integer enrolled) { this.enrolled = enrolled; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
}
