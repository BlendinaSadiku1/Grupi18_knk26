package app.dto;

import app.enums.UserRole;

public class LoginResponseDto {
    private int id;
    private String fullName;
    private String email;
    private UserRole role;

    public LoginResponseDto(int id, String fullName, String email, UserRole role) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public UserRole getRole() { return role; }
}
