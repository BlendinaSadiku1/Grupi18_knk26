package app.dto;

import app.enums.UserRole;
import java.time.LocalDateTime;

public class UserResponseDto {
    private int id;
    private String fullName;
    private String email;
    private UserRole role;
    private LocalDateTime createdAt;

    public UserResponseDto(int id, String fullName, String email, UserRole role, LocalDateTime createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public UserRole getRole() { return role; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
