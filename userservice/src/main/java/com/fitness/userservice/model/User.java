//package com.fitness.userservice.model;
//
//
//import jakarta.persistence.*;
//import lombok.Data;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;
//
//import java.time.LocalDateTime;
//import java.util.Objects;
//
//@Entity
//@Table(name = "users")
//@Data
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.UUID)
//    private String id;
//
//    @Column(unique = true)
//    private String email;
//
//    @Column(nullable = false)
//    private String password;
//
//    private String firstName;
//
//    private String lastName;
//
//    @Enumerated(EnumType.STRING)
//    private UserRole role = UserRole.USER;
//
//    @CreationTimestamp
//    private LocalDateTime createdAt;
//
//    @UpdateTimestamp
//    private LocalDateTime updatedAt;
//}
//
////    // No-args constructor (required by JPA)
////    public User() {
////    }
////
////    // All-args constructor
////    public User(String id, String email, String password, String firstName, String lastName,
////                UserRole role, LocalDateTime createdAt, LocalDateTime updatedAt) {
////        this.id = id;
////        this.email = email;
////        this.password = password;
////        this.firstName = firstName;
////        this.lastName = lastName;
////        this.role = role;
////        this.createdAt = createdAt;
////        this.updatedAt = updatedAt;
////    }
////
////    // Getters and Setters
////    public String getId() {
////        return id;
////    }
////
////    public void setId(String id) {
////        this.id = id;
////    }
////
////    public String getEmail() {
////        return email;
////    }
////
////    public void setEmail(String email) {
////        this.email = email;
////    }
////
////    public String getPassword() {
////        return password;
////    }
////
////    public void setPassword(String password) {
////        this.password = password;
////    }
////
////    public String getFirstName() {
////        return firstName;
////    }
////
////    public void setFirstName(String firstName) {
////        this.firstName = firstName;
////    }
////
////    public String getLastName() {
////        return lastName;
////    }
////
////    public void setLastName(String lastName) {
////        this.lastName = lastName;
////    }
////
////    public UserRole getRole() {
////        return role;
////    }
////
////    public void setRole(UserRole role) {
////        this.role = role;
////    }
////
////    public LocalDateTime getCreatedAt() {
////        return createdAt;
////    }
////
////    public void setCreatedAt(LocalDateTime createdAt) {
////        this.createdAt = createdAt;
////    }
////
////    public LocalDateTime getUpdatedAt() {
////        return updatedAt;
////    }
////
////    public void setUpdatedAt(LocalDateTime updatedAt) {
////        this.updatedAt = updatedAt;
////    }
////
////    // equals and hashCode (based on id)
////    @Override
////    public boolean equals(Object o) {
////        if (this == o) return true;
////        if (!(o instanceof User user)) return false;
////        return Objects.equals(id, user.id);
////    }
////
////    @Override
////    public int hashCode() {
////        return Objects.hash(id);
////    }
////
////    // toString
////    @Override
////    public String toString() {
////        return "User{" +
////                "id='" + id + '\'' +
////                ", email='" + email + '\'' +
////                ", firstName='" + firstName + '\'' +
////                ", lastName='" + lastName + '\'' +
////                ", role=" + role +
////                ", createdAt=" + createdAt +
////                ", updatedAt=" + updatedAt +
////                '}';
////    }
