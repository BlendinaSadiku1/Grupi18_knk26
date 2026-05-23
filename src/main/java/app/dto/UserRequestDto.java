package app.dto;

import app.enums.UserRole;

public class UserRequestDto {
    private String fullName;
    private String email;
    private String password;
    private UserRole role;

    public UserRequestDto(String fullName, String email, String password, UserRole role) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public UserRole getRole() { return role; }
}
