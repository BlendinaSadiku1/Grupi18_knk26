package app.services;

import app.dto.UserResponseDto;
import app.enums.UserRole;
import app.models.User;
import app.repository.UserRepository;

import java.util.List;

public class AdminService {
    private final UserRepository userRepository = new UserRepository();

    public List<UserResponseDto> getUsers() {
        return userRepository.findAll().stream().map(this::toResponse).toList();
    }

    public boolean updateUserRole(int userId, UserRole role) {
        return userRepository.updateRole(userId, role);
    }

    public boolean deleteUser(int userId) {
        return userRepository.deleteById(userId);
    }

    private UserResponseDto toResponse(User user) {
        return new UserResponseDto(user.getId(), user.getFullName(), user.getEmail(), user.getRole(), user.getCreatedAt());
    }
}
