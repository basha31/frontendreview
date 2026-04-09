package com.career.platform.model;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@NoArgsConstructor
public class CareerPath {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    private String category;
    private String icon;
    private String color;
    
    @Column(length = 1000)
    private String description;
    
    private String avgSalary;
    private String growthRate;
    private String education;
    private String demand;
    
    @ElementCollection
    private List<String> skills;
    
    @ElementCollection
    private List<String> topCompanies;
    
    @ElementCollection
    private List<String> roadmap;

    public CareerPath(Long id, String title, String category, String icon, String color, String description, String avgSalary, String growthRate, String education, String demand, List<String> skills, List<String> topCompanies, List<String> roadmap) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.icon = icon;
        this.color = color;
        this.description = description;
        this.avgSalary = avgSalary;
        this.growthRate = growthRate;
        this.education = education;
        this.demand = demand;
        this.skills = skills;
        this.topCompanies = topCompanies;
        this.roadmap = roadmap;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAvgSalary() { return avgSalary; }
    public void setAvgSalary(String avgSalary) { this.avgSalary = avgSalary; }
    public String getGrowthRate() { return growthRate; }
    public void setGrowthRate(String growthRate) { this.growthRate = growthRate; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public String getDemand() { return demand; }
    public void setDemand(String demand) { this.demand = demand; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
    public List<String> getTopCompanies() { return topCompanies; }
    public void setTopCompanies(List<String> topCompanies) { this.topCompanies = topCompanies; }
    public List<String> getRoadmap() { return roadmap; }
    public void setRoadmap(List<String> roadmap) { this.roadmap = roadmap; }
}
