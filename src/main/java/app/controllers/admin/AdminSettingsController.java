package app.controllers.admin;

import app.enums.LanguageType;
import app.services.LanguageService;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class AdminSettingsController {
    @FXML private RadioButton englishRadio;
    @FXML private RadioButton albanianRadio;
    @FXML private CheckBox keyboardHintsCheck;
    @FXML private CheckBox largeTextCheck;
    @FXML private TextField displayNameField;
    @FXML private Label settingsLabel;

    private final ToggleGroup languageToggleGroup = new ToggleGroup();

    @FXML
    private void initialize() {
        englishRadio.setToggleGroup(languageToggleGroup);
        albanianRadio.setToggleGroup(languageToggleGroup);

        if (LanguageService.getCurrentLanguage() == LanguageType.SQ) {
            albanianRadio.setSelected(true);
        } else {
            englishRadio.setSelected(true);
        }
    }

    @FXML
    private void applySettings() {
        if (albanianRadio.isSelected()) {
            LanguageService.setLanguage(LanguageType.SQ);
        } else {
            LanguageService.setLanguage(LanguageType.EN);
        }

        String displayName = displayNameField.getText() == null || displayNameField.getText().isBlank()
                ? "not set"
                : displayNameField.getText().trim();

        settingsLabel.setText("Settings applied. Language: " + LanguageService.getCurrentLanguage()
                + ", keyboard hints: " + yesNo(keyboardHintsCheck.isSelected())
                + ", large text: " + yesNo(largeTextCheck.isSelected())
                + ", display name example: " + displayName + ".");
    }

    private String yesNo(boolean value) {
        return value ? "yes" : "no";
    }
}
