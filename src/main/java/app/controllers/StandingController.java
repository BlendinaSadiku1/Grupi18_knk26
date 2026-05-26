package app.controllers;

import app.dto.LeagueResponseDto;
import app.dto.StandingResponseDto;
import app.services.LanguageService;
import app.services.LeagueService;
import app.services.StandingService;
import app.utils.AlertUtil;
import app.utils.SessionManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class StandingController {
    @FXML private Label titleLabel;
    @FXML private Label leagueLabel;
    @FXML private Button recalculateButton;
    @FXML private ComboBox<LeagueResponseDto> leagueCombo;
    @FXML private TableView<StandingResponseDto> table;
    @FXML private TableColumn<StandingResponseDto, String> teamColumn;
    @FXML private TableColumn<StandingResponseDto, Integer> playedColumn;
    @FXML private TableColumn<StandingResponseDto, Integer> winsColumn;
    @FXML private TableColumn<StandingResponseDto, Integer> drawsColumn;
    @FXML private TableColumn<StandingResponseDto, Integer> lossesColumn;
    @FXML private TableColumn<StandingResponseDto, Integer> gfColumn;
    @FXML private TableColumn<StandingResponseDto, Integer> gaColumn;
    @FXML private TableColumn<StandingResponseDto, Integer> gdColumn;
    @FXML private TableColumn<StandingResponseDto, Integer> pointsColumn;

    private final LeagueService leagueService = new LeagueService();
    private final StandingService standingService = new StandingService();

    @FXML private void initialize() {
        applyTranslations();
        boolean admin = SessionManager.isAdmin();
        recalculateButton.setVisible(admin);
        recalculateButton.setManaged(admin);

        teamColumn.setCellValueFactory(new PropertyValueFactory<>("teamName"));
        playedColumn.setCellValueFactory(new PropertyValueFactory<>("played"));
        winsColumn.setCellValueFactory(new PropertyValueFactory<>("wins"));
        drawsColumn.setCellValueFactory(new PropertyValueFactory<>("draws"));
        lossesColumn.setCellValueFactory(new PropertyValueFactory<>("losses"));
        gfColumn.setCellValueFactory(new PropertyValueFactory<>("goalsFor"));
        gaColumn.setCellValueFactory(new PropertyValueFactory<>("goalsAgainst"));
        gdColumn.setCellValueFactory(new PropertyValueFactory<>("goalDifference"));
        pointsColumn.setCellValueFactory(new PropertyValueFactory<>("points"));
        leagueCombo.setItems(FXCollections.observableArrayList(leagueService.getAll()));
        leagueCombo.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> loadTable());
        if (!leagueCombo.getItems().isEmpty()) leagueCombo.getSelectionModel().selectFirst();
    }

    @FXML private void recalculate() {
        if (!SessionManager.isAdmin()) {
            AlertUtil.warning(LanguageService.text("access.denied.title"), LanguageService.text("access.denied.message"));
            return;
        }
        LeagueResponseDto league = leagueCombo.getValue();
        if (league == null) { AlertUtil.warning(LanguageService.text("standings"), LanguageService.text("standings.choose.league")); return; }
        try {
            standingService.recalculateByLeagueId(league.getId());
            loadTable();
        } catch (Exception e) { AlertUtil.error(LanguageService.text("standings.error"), e); }
    }

    private void loadTable() {
        LeagueResponseDto league = leagueCombo.getValue();
        if (league == null) return;
        table.setItems(FXCollections.observableArrayList(standingService.getByLeagueId(league.getId())));
    }

    private void applyTranslations() {
        titleLabel.setText(LanguageService.text("standings"));
        leagueLabel.setText(LanguageService.text("leagues"));
        recalculateButton.setText(LanguageService.text("recalculate"));
        teamColumn.setText(LanguageService.text("teams"));
        playedColumn.setText(LanguageService.text("standing.played"));
        winsColumn.setText(LanguageService.text("standing.wins"));
        drawsColumn.setText(LanguageService.text("standing.draws"));
        lossesColumn.setText(LanguageService.text("standing.losses"));
        gfColumn.setText(LanguageService.text("standing.gf"));
        gaColumn.setText(LanguageService.text("standing.ga"));
        gdColumn.setText(LanguageService.text("standing.gd"));
        pointsColumn.setText(LanguageService.text("standing.points"));
    }
}
