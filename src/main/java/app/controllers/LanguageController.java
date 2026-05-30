package app.controllers;

import app.enums.LanguageType;
import app.services.LanguageService;

public class LanguageController {
    public void switchToEnglish() {
        LanguageService.setLanguage(LanguageType.EN);
    }

    public void switchToAlbanian() {
        LanguageService.setLanguage(LanguageType.SQ);
    }
}
