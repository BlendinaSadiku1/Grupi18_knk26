package app.utils;

import app.dto.LoginResponseDto;
import app.enums.UserRole;

public final class SessionManager {
    private static LoginResponseDto currentUser;

    private SessionManager() {}

    public static void login(LoginResponseDto user) {
        currentUser = user;
    }

    public static void logout() {
        currentUser = null;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static boolean isAdmin() {
        return currentUser != null && currentUser.getRole() == UserRole.ADMIN;
    }

    public static LoginResponseDto getCurrentUser() {
        return currentUser;
    }
}
