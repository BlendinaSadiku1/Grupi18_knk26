package app.utils;

import javafx.scene.control.Alert;

/** Utility class for JavaFX alerts. */
public final class AlertUtil {
    private AlertUtil() {}

    public static void info(String title, String message) {
        show(Alert.AlertType.INFORMATION, title, message);
    }

    public static void error(String title, String message) {
        show(Alert.AlertType.ERROR, title, clean(message));
    }

    public static void error(String title, Throwable throwable) {
        show(Alert.AlertType.ERROR, title, rootMessage(throwable));
    }

    public static void warning(String title, String message) {
        show(Alert.AlertType.WARNING, title, message);
    }

    private static void show(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(clean(message));
        alert.showAndWait();
    }

    private static String rootMessage(Throwable throwable) {
        if (throwable == null) return "Unknown error.";
        Throwable root = throwable;
        while (root.getCause() != null) {
            root = root.getCause();
        }
        String message = root.getMessage();
        if (message == null || message.isBlank()) {
            message = throwable.getMessage();
        }
        return clean(message == null || message.isBlank() ? root.getClass().getSimpleName() : message);
    }

    private static String clean(String message) {
        return message == null || message.isBlank() ? "Unknown error." : message;
    }
}
