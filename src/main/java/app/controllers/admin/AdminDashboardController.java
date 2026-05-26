package app.controllers.admin;

import app.dto.StatisticsDto;
import app.services.DashboardService;
import app.utils.AlertUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class AdminDashboardController {
    @FXML private Label summaryLabel;
    @FXML private StackPane adminContent;
    private final DashboardService dashboardService = new DashboardService();

    @FXML
    private void initialize() {
        StatisticsDto stats = dashboardService.getStatistics();
        summaryLabel.setText("Admin overview: " + stats.getTotalUsers() + " users, " + stats.getTotalTeams() +
                " teams, " + stats.getTotalMatches() + " matches.");
    }

    @FXML private void showUsers() { load("/views/admin/admin-users.fxml"); }
    @FXML private void showLeagues() { load("/views/admin/admin-leagues.fxml"); }
    @FXML private void showTeams() { load("/views/admin/admin-teams.fxml"); }
    @FXML private void showPlayers() { load("/views/admin/admin-players.fxml"); }
    @FXML private void showMatches() { load("/views/admin/admin-matches.fxml"); }
    @FXML private void showSettings() { load("/views/admin/admin-settings.fxml"); }

    private void load(String resource) {
        try {
            Node node = FXMLLoader.load(getClass().getResource(resource));
            adminContent.getChildren().setAll(node);
        } catch (Exception e) {
            AlertUtil.error("Admin navigation error", e);
        }
    }
}
