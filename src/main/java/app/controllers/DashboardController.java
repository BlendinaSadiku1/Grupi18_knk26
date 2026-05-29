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

    @FXML
    private void initialize() {
        applyTranslations();
        loadDashboard();
        loadPredictionCombos();
    }

    @FXML
    private void refreshStats() {
        loadDashboard();
    }

    @FXML
    private void calculatePrediction() {
        try {
            LeagueResponseDto league = leagueCombo.getValue();
            TeamResponseDto home = homeTeamCombo.getValue();
            TeamResponseDto away = awayTeamCombo.getValue();
            if (league == null || home == null || away == null) {
                AlertUtil.warning(LanguageService.text("prediction"), LanguageService.text("prediction.choose.teams"));
                return;
            }
            if (home.getId() == away.getId()) {
                AlertUtil.warning(LanguageService.text("prediction"), LanguageService.text("prediction.same.team"));
                return;
            }
            standingService.recalculateByLeagueId(league.getId());
            PredictionDto prediction = aiService.predict(league.getId(), home, away);
            predictionLabel.setText(
                    LanguageService.text("prediction.winner") + ": " + prediction.getPredictedWinner() + "\n" +
                            home.getName() + ": " + prediction.getHomeWinChance() + "% | " +
                            LanguageService.text("draw") + ": " + prediction.getDrawChance() + "% | " +
                            away.getName() + ": " + prediction.getAwayWinChance() + "%\n" + prediction.getReason()
            );
            loadDashboard();
        } catch (Exception e) {
            AlertUtil.error(LanguageService.text("prediction.error"), e);
        }
    }

    private void loadDashboard() {
        dashboardService.recalculateAllStandings();
        loadStats();
        loadCharts();
        loadBiInsights();
    }

    private void loadStats() {
        StatisticsDto stats = dashboardService.getStatistics();
        leaguesLabel.setText(String.valueOf(stats.getTotalLeagues()));
        teamsLabel.setText(String.valueOf(stats.getTotalTeams()));
        playersLabel.setText(String.valueOf(stats.getTotalPlayers()));
        matchesLabel.setText(String.valueOf(stats.getTotalMatches()));
        finishedMatchesLabel.setText(String.valueOf(stats.getFinishedMatches()));
        scheduledMatchesLabel.setText(String.valueOf(stats.getScheduledMatches()));
        usersLabel.setText(String.valueOf(stats.getTotalUsers()));
        totalGoalsLabel.setText(String.valueOf(stats.getTotalGoals()));
        averageGoalsLabel.setText(String.valueOf(stats.getAverageGoalsPerFinishedMatch()));
    }

    private void loadCharts() {
        setBarChartData(topTeamsChart, dashboardService.getTopTeamsByPoints(5), LanguageService.text("chart.points"));
        setBarChartData(goalsChart, dashboardService.getGoalsForByTeam(8), LanguageService.text("chart.goals"));
        setPieChartData(statusPieChart, dashboardService.getMatchStatusDistribution());
        setLineChartData(matchesPerMonthChart, dashboardService.getMatchesPerMonth(), LanguageService.text("chart.matches"));
    }

    private void loadBiInsights() {
        biInsightsBox.getChildren().clear();
        List<String> insights = dashboardService.getBusinessInsights();
        for (String insight : insights) {
            Label label = new Label("• " + insight);
            label.setWrapText(true);
            label.getStyleClass().add("insight-label");
            biInsightsBox.getChildren().add(label);
        }
    }

    private void setBarChartData(BarChart<String, Number> chart, Map<String, Number> values, String seriesName) {
        chart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName(seriesName);
        values.forEach((label, value) -> series.getData().add(new XYChart.Data<>(label, value)));
        chart.getData().add(series);
        chart.setLegendVisible(false);
    }

    private void setLineChartData(LineChart<String, Number> chart, Map<String, Number> values, String seriesName) {
        chart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName(seriesName);
        values.forEach((label, value) -> series.getData().add(new XYChart.Data<>(label, value)));
        chart.getData().add(series);
        chart.setLegendVisible(false);
    }

    private void setPieChartData(PieChart chart, Map<String, Number> values) {
        chart.getData().clear();
        values.forEach((label, value) -> chart.getData().add(new PieChart.Data(label + " (" + value + ")", value.doubleValue())));
    }

    private void loadPredictionCombos() {
        leagueCombo.setItems(FXCollections.observableArrayList(leagueService.getAll()));
        leagueCombo.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> loadTeamsForLeague());
        if (!leagueCombo.getItems().isEmpty()) leagueCombo.getSelectionModel().selectFirst();
    }

    private void loadTeamsForLeague() {
        LeagueResponseDto league = leagueCombo.getValue();
        if (league == null) return;
        var teams = FXCollections.observableArrayList(teamService.getByLeagueId(league.getId()));
        homeTeamCombo.setItems(teams);
        awayTeamCombo.setItems(FXCollections.observableArrayList(teams));
        if (!teams.isEmpty()) {
            homeTeamCombo.getSelectionModel().selectFirst();
            if (teams.size() > 1) awayTeamCombo.getSelectionModel().select(1);
        }
    }

    private void applyTranslations() {
        titleLabel.setText(LanguageService.text("dashboard"));
        subtitleLabel.setText(LanguageService.text("dashboard.subtitle"));
        refreshButton.setText(LanguageService.text("refresh"));

        leaguesTitleLabel.setText(LanguageService.text("leagues"));
        teamsTitleLabel.setText(LanguageService.text("teams"));
        playersTitleLabel.setText(LanguageService.text("players"));
        matchesTitleLabel.setText(LanguageService.text("matches"));
        finishedMatchesTitleLabel.setText(LanguageService.text("finished.matches"));
        scheduledMatchesTitleLabel.setText(LanguageService.text("scheduled.matches"));
        usersTitleLabel.setText(LanguageService.text("users"));
        totalGoalsTitleLabel.setText(LanguageService.text("total.goals"));
        averageGoalsTitleLabel.setText(LanguageService.text("average.goals"));

        chartsTitleLabel.setText(LanguageService.text("dashboard.charts"));
        topTeamsChart.setTitle(LanguageService.text("chart.top.points"));
        goalsChart.setTitle(LanguageService.text("chart.goals.by.team"));
        statusPieChart.setTitle(LanguageService.text("chart.match.status"));
        matchesPerMonthChart.setTitle(LanguageService.text("chart.matches.per.month"));

        biTitleLabel.setText(LanguageService.text("bi.insights"));
        aiTitleLabel.setText(LanguageService.text("ai.prediction"));
        predictButton.setText(LanguageService.text("predict"));
        leagueCombo.setPromptText(LanguageService.text("leagues"));
        homeTeamCombo.setPromptText(LanguageService.text("match.home.team"));
        awayTeamCombo.setPromptText(LanguageService.text("match.away.team"));
        predictionLabel.setText(LanguageService.text("prediction.default"));
    }
}
