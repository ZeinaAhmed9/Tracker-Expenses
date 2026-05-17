package apa.project.tracker.expenses.model;

import apa.project.tracker.expenses.DTO.RegisterDTO;
import jakarta.persistence.*;

@Entity
@Table(name = "allusers")
@Inheritance(strategy = InheritanceType.JOINED)   // ← add this
// discriminator column removed to avoid duplicate mapping with `role` field
public abstract class GeneralUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String role;

//-------------------------Constructor:--------------------------
    public GeneralUser(){
    }
    public GeneralUser(String email, String password, String role, String username) {
        this.email = email;
        this.password = password;
        this.role = role;
        this.username = username;
    }

    // In GeneralUser.java
    public GeneralUser(RegisterDTO data) {
        this.username = data.getUsername();
        this.email = data.getEmail();
        this.password = data.getPassword();
        this.role = data.getRole();
    }
    //----------------------Getters & Setters:-------------------------
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {// used for changing username
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {// used in changing email
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {//used in changing password
        this.password = password;
    }
}
