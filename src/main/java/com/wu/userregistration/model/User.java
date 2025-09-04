package com.wu.userregistration.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity // Class is JPA entity & will be stored in DB
@Table(name = "users") // table name in DB
public class User {
    @Id // This field is Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Autoincrement
    private Long id;

    @NotBlank(message = "Login cannot be empty");
    @Size(min = 3, max = 50, message = "Login should contain at least 3 symbols, up to 50 symbols");
    @Column(unique = true, nullable = false);
    private String login;

    @NotBlank(message = "Password cannot be empty");
    @Size(min = 6, message = "Password should contain at least 6 symbols");
    @Column(unique = true, nullable = false);
    private String password;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "is_admin")
    private Boolean isAdmin = false;

    //Конструкторы
    public User() {}

    public User(String login, String password) {
        this.login = login;
        this.password = password;
    }

    // Геттеры и сеттеры
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getLogin() {return login;}
    public void setLogin(String login) {this.login = login;}

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}

    public LocalDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(LocalDateTime createdAt) {this.createdAt = createdAt;}

    public LocalDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(LocalDateTime updatedAt) {this.updatedAt = updatedAt;}

    public Boolean getIsAdmin() {return isAdmin;}
    public void setIsAdmin(Boolean isAdmin) {this.isAdmin = isAdmin;}

    //Методы для автоматического заполнения дат
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}