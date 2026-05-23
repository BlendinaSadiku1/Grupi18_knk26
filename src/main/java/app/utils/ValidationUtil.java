package app.utils;

import app.exceptions.InvalidInputException;

public final class ValidationUtil {
    private ValidationUtil() {}

    public static void requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " is required.");
        }
    }

    public static void requireEmail(String email) {
        requireText(email, "Email");
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new InvalidInputException("Email format is invalid.");
        }
    }

    public static void requirePassword(String password) {
        requireText(password, "Password");
        if (password.length() < 6) {
            throw new InvalidInputException("Password must contain at least 6 characters.");
        }
    }

    public static int parseInt(String text, String fieldName) {
        try {
            return Integer.parseInt(text.trim());
        } catch (Exception e) {
            throw new InvalidInputException(fieldName + " must be a valid number.");
        }
    }

    public static void requirePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be greater than zero.");
        }
    }

    public static void requireNonNegative(int value, String fieldName) {
        if (value < 0) {
            throw new InvalidInputException(fieldName + " cannot be negative.");
        }
    }
}
