package com.career.platform.model;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "users")
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String email;
    private String password;
    private String role; // 'ADMIN' or 'USER'
    
    @ElementCollection
    private List<Long> savedCareerIds;

    public User(Long id, String name, String email, String password, String role, List<Long> savedCareerIds) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.savedCareerIds = savedCareerIds;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public List<Long> getSavedCareerIds() { return savedCareerIds; }
    public void setSavedCareerIds(List<Long> savedCareerIds) { this.savedCareerIds = savedCareerIds; }
}
