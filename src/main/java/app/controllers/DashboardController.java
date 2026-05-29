package app.controllers;

import app.dto.LeagueResponseDto;
import app.dto.PredictionDto;
import app.dto.StatisticsDto;
import app.dto.TeamResponseDto;
import app.services.*;
import app.utils.AlertUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Map;

public class DashboardController {
    @FXML
    private Label titleLabel;
    @FXML
    private Label subtitleLabel;
    @FXML
    private Button refreshButton;

    @FXML
    private Label leaguesTitleLabel;
    @FXML
    private Label teamsTitleLabel;
    @FXML
    private Label playersTitleLabel;
    @FXML
    private Label matchesTitleLabel;
    @FXML
    private Label finishedMatchesTitleLabel;
    @FXML
    private Label scheduledMatchesTitleLabel;
    @FXML
    private Label usersTitleLabel;
    @FXML
    private Label totalGoalsTitleLabel;
    @FXML
    private Label averageGoalsTitleLabel;

    @FXML
    private Label leaguesLabel;
    @FXML
    private Label teamsLabel;
    @FXML
    private Label playersLabel;
    @FXML
    private Label matchesLabel;
    @FXML
    private Label finishedMatchesLabel;
    @FXML
    private Label scheduledMatchesLabel;
    @FXML
    private Label usersLabel;
    @FXML
    private Label totalGoalsLabel;
    @FXML
    private Label averageGoalsLabel;

    @FXML
    private Label chartsTitleLabel;
    @FXML
    private BarChart<String, Number> topTeamsChart;
    @FXML
    private BarChart<String, Number> goalsChart;
    @FXML
    private PieChart statusPieChart;
    @FXML
    private LineChart<String, Number> matchesPerMonthChart;

    @FXML
    private Label biTitleLabel;
    @FXML
    private VBox biInsightsBox;

    @FXML
    private Label aiTitleLabel;
    @FXML
    private ComboBox<LeagueResponseDto> leagueCombo;
    @FXML
    private ComboBox<TeamResponseDto> homeTeamCombo;
    @FXML
    private ComboBox<TeamResponseDto> awayTeamCombo;
    @FXML
    private Button predictButton;
    @FXML
    private Label predictionLabel;

    private final DashboardService dashboardService = new DashboardService();
    private final LeagueService leagueService = new LeagueService();
    private final TeamService teamService = new TeamService();
    private final StandingService standingService = new StandingService();
    private final AIService aiService = new AIService();
}
