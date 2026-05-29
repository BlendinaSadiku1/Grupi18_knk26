package app.controllers;

import app.enums.LanguageType;
import app.services.LanguageService;
import app.utils.AlertUtil;
import app.utils.SessionManager;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.net.URL;

public class MainController {
    @FXML private StackPane contentArea;
    @FXML private Label appTitleLabel;
    @FXML private Label userLabel;
    @FXML private Label statusLabel;

    @FXML private Menu fileMenu;
    @FXML private Menu languageMenu;
    @FXML private Menu helpMenu;
    @FXML private MenuItem dashboardMenuItem;
    @FXML private MenuItem logoutMenuItem;
    @FXML private MenuItem englishMenuItem;
    @FXML private MenuItem albanianMenuItem;
    @FXML private MenuItem helpMenuItem;

    @FXML private Button dashboardButton;
    @FXML private Button leaguesButton;
    @FXML private Button teamsButton;
    @FXML private Button playersButton;
    @FXML private Button matchesButton;
    @FXML private Button standingsButton;
    @FXML private Button adminButton;
    @FXML private Button helpButton;
    @FXML private Button logoutButton;

    private String currentPageResource = "/views/dashboard.fxml";
    private String currentStatusKey = "status.dashboard.loaded";

    @FXML
    private void initialize() {
        if (!SessionManager.isLoggedIn()) {
            AlertUtil.warning("Session", "Please login first.");
            return;
        }

        applyRolePermissions();
        applyTranslations();
        updateUserLabel();
        configureMenuAccelerators();
        configureAccessibility();
        configureShortcutContextMenu();
        Platform.runLater(this::configureGlobalShortcuts);
        showDashboard();
    }

    @FXML private void showDashboard() { loadPage("/views/dashboard.fxml", "status.dashboard.loaded"); }
    @FXML private void showStandings() { loadPage("/views/standings.fxml", "status.standings.loaded"); }
    @FXML private void showHelp() { loadPage("/views/help.fxml", "status.help.loaded"); }

    @FXML private void showLeagues() { loadAdminOnlyPage("/views/leagues.fxml", "status.leagues.loaded"); }
    @FXML private void showTeams() { loadAdminOnlyPage("/views/teams.fxml", "status.teams.loaded"); }
    @FXML private void showPlayers() { loadAdminOnlyPage("/views/players.fxml", "status.players.loaded"); }

    @FXML
    private void showMatches() {
        if (SessionManager.isAdmin()) {
            loadPage("/views/matches.fxml", "status.matches.loaded");
        } else {
            loadPage("/views/match-results.fxml", "status.matches.loaded");
        }
    }

    @FXML
    private void showAdminPanel() {
        if (!SessionManager.isAdmin()) {
            AlertUtil.warning(LanguageService.text("access.denied.title", "Access denied"),
                    LanguageService.text("access.denied.message", "Only administrators can open this page."));
            return;
        }
        loadPage("/views/admin/admin-dashboard.fxml", "status.admin.loaded");
    }

    @FXML
    private void setEnglish() {
        LanguageService.setLanguage(LanguageType.EN);
        applyTranslations();
        configureShortcutContextMenu();
        reloadCurrentPage();
    }

    @FXML
    private void setAlbanian() {
        LanguageService.setLanguage(LanguageType.SQ);
        applyTranslations();
        configureShortcutContextMenu();
        reloadCurrentPage();
    }

    @FXML
    private void logout() {
        try {
            SessionManager.logout();
            Parent root = FXMLLoader.load(getClass().getResource("/views/login.fxml"));
            Stage stage = (Stage) contentArea.getScene().getWindow();
            stage.setScene(new Scene(root, 1100, 720));
        } catch (Exception e) {
            AlertUtil.error(LanguageService.text("logout.error", "Logout error"), e);
        }
    }

    private void applyRolePermissions() {
        boolean admin = SessionManager.isAdmin();
        setVisibleAndManaged(adminButton, admin);
        setVisibleAndManaged(leaguesButton, admin);
        setVisibleAndManaged(teamsButton, admin);
        setVisibleAndManaged(playersButton, admin);
        setVisibleAndManaged(matchesButton, true);
    }

    private void applyTranslations() {
        appTitleLabel.setText("⚽ " + LanguageService.text("app.title"));

        fileMenu.setText(LanguageService.text("menu.file"));
        languageMenu.setText(LanguageService.text("menu.language"));
        helpMenu.setText(LanguageService.text("menu.help"));
        dashboardMenuItem.setText(LanguageService.text("dashboard"));
        logoutMenuItem.setText(LanguageService.text("logout"));
        englishMenuItem.setText(LanguageService.text("english"));
        albanianMenuItem.setText(LanguageService.text("albanian"));
        helpMenuItem.setText(LanguageService.text("help"));

        dashboardButton.setText("🏠  " + LanguageService.text("dashboard"));
        leaguesButton.setText("🏆  " + LanguageService.text("leagues"));
        teamsButton.setText("🛡  " + LanguageService.text("teams"));
        playersButton.setText("👟  " + LanguageService.text("players"));
        matchesButton.setText("📅  " + LanguageService.text("matches"));
        standingsButton.setText("📊  " + LanguageService.text("standings"));
        adminButton.setText("⚙  " + LanguageService.text("admin"));
        helpButton.setText("❔  " + LanguageService.text("help"));
        logoutButton.setText("⎋  " + LanguageService.text("logout"));

        statusLabel.setText(LanguageService.text(currentStatusKey, LanguageService.text("status.ready", "Ready")) +
                "   |   Ctrl+D Dashboard   Ctrl+M Matches   Ctrl+S Standings   Ctrl+H Help");
        updateUserLabel();
    }

    private void updateUserLabel() {
        if (SessionManager.getCurrentUser() != null) {
            userLabel.setText(SessionManager.getCurrentUser().getFullName() + "  •  " + SessionManager.getCurrentUser().getRole());
        }
    }

    private void configureMenuAccelerators() {
        dashboardMenuItem.setAccelerator(new KeyCodeCombination(KeyCode.D, KeyCombination.CONTROL_DOWN));
        logoutMenuItem.setAccelerator(new KeyCodeCombination(KeyCode.L, KeyCombination.CONTROL_DOWN));
        englishMenuItem.setAccelerator(new KeyCodeCombination(KeyCode.DIGIT1, KeyCombination.CONTROL_DOWN));
        albanianMenuItem.setAccelerator(new KeyCodeCombination(KeyCode.DIGIT2, KeyCombination.CONTROL_DOWN));
        helpMenuItem.setAccelerator(new KeyCodeCombination(KeyCode.H, KeyCombination.CONTROL_DOWN));
    }

    private void configureGlobalShortcuts() {
        if (contentArea.getScene() == null) return;
        Scene scene = contentArea.getScene();
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.D, KeyCombination.CONTROL_DOWN), this::showDashboard);
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.M, KeyCombination.CONTROL_DOWN), this::showMatches);
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN), this::showStandings);
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.H, KeyCombination.CONTROL_DOWN), this::showHelp);
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.L, KeyCombination.CONTROL_DOWN), this::logout);
    }

    private void configureAccessibility() {
        Button[] orderedButtons = {dashboardButton, matchesButton, standingsButton, leaguesButton, teamsButton,
                playersButton, adminButton, helpButton, logoutButton};
        for (Button button : orderedButtons) {
            button.setFocusTraversable(true);
            button.setAccessibleText(button.getText());
        }
        contentArea.setFocusTraversable(true);
    }

    private void configureShortcutContextMenu() {
        ContextMenu shortcutMenu = new ContextMenu();

        MenuItem dashboardItem = new MenuItem(LanguageService.text("shortcut.dashboard", "Dashboard"));
        dashboardItem.setOnAction(event -> showDashboard());

        MenuItem matchesItem = new MenuItem(LanguageService.text("shortcut.matches", "Matches"));
        matchesItem.setOnAction(event -> showMatches());

        MenuItem standingsItem = new MenuItem(LanguageService.text("shortcut.standings", "Standings"));
        standingsItem.setOnAction(event -> showStandings());

        MenuItem helpItem = new MenuItem(LanguageService.text("shortcut.help", "Help"));
        helpItem.setOnAction(event -> showHelp());

        shortcutMenu.getItems().setAll(dashboardItem, matchesItem, standingsItem, helpItem);
        contentArea.setOnContextMenuRequested(event ->
                shortcutMenu.show(contentArea, event.getScreenX(), event.getScreenY()));
    }

    private void loadAdminOnlyPage(String resource, String statusKey) {
        if (!SessionManager.isAdmin()) {
            AlertUtil.warning(LanguageService.text("access.denied.title", "Access denied"),
                    LanguageService.text("access.denied.message", "Only administrators can use CRUD pages."));
            return;
        }
        loadPage(resource, statusKey);
    }

    private void loadPage(String resource, String statusKey) {
        try {
            URL url = getClass().getResource(resource);
            if (url == null) {
                throw new IllegalStateException("FXML file not found: " + resource);
            }
            Node node = FXMLLoader.load(url);
            contentArea.getChildren().setAll(node);
            currentPageResource = resource;
            currentStatusKey = statusKey;
            statusLabel.setText(LanguageService.text(statusKey, "Loaded") +
                    "   |   Ctrl+D Dashboard   Ctrl+M Matches   Ctrl+S Standings   Ctrl+H Help");
        } catch (Exception e) {
            AlertUtil.error(LanguageService.text("page.load.error", "Page load error"), e);
        }
    }

    private void reloadCurrentPage() {
        loadPage(currentPageResource, currentStatusKey);
        statusLabel.setText(LanguageService.text("language.changed"));
    }

    private void setVisibleAndManaged(Button button, boolean visible) {
        button.setVisible(visible);
        button.setManaged(visible);
    }
}
