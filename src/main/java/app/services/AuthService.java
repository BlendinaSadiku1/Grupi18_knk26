package app.services;

import app.dto.LoginRequestDto;
import app.dto.LoginResponseDto;
import app.dto.UserRequestDto;
import app.enums.UserRole;
import app.exceptions.InvalidInputException;
import app.models.User;
import app.repository.UserRepository;
import app.utils.PasswordHasher;
import app.utils.ValidationUtil;

import java.util.List;

public class AuthService {
    private final UserRepository userRepository = new UserRepository();

    public LoginResponseDto login(LoginRequestDto request) {
        ValidationUtil.requireEmail(request.getEmail());
        ValidationUtil.requireText(request.getPassword(), "Password");

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidInputException("Invalid email or password."));

        if (!PasswordHasher.verify(request.getPassword(), user.getPasswordHash())) {
            throw new InvalidInputException("Invalid email or password.");
        }

        return toLoginResponse(user);
    }

    public LoginResponseDto register(UserRequestDto request) {
        ValidationUtil.requireText(request.getFullName(), "Full name");
        ValidationUtil.requireEmail(request.getEmail());
        ValidationUtil.requirePassword(request.getPassword());

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new InvalidInputException("This email is already registered.");
        }

        User user = new User();
        user.setFullName(request.getFullName().trim());
        user.setEmail(request.getEmail().trim().toLowerCase());
        user.setPasswordHash(PasswordHasher.hash(request.getPassword()));
        user.setRole(request.getRole() == null ? UserRole.USER : request.getRole());
        return toLoginResponse(userRepository.create(user));
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    private LoginResponseDto toLoginResponse(User user) {
        return new LoginResponseDto(user.getId(), user.getFullName(), user.getEmail(), user.getRole());
    }
    public boolean resetPassword(String email, String newPassword) {
        return userRepository.updatePasswordByEmail(email, newPassword);
    }
}
