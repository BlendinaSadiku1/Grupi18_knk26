package app.controllers;

import app.dto.LeagueResponseDto;
import app.dto.MatchRequestDto;
import app.dto.MatchResponseDto;
import app.dto.TeamResponseDto;
import app.enums.MatchStatus;
import app.services.LeagueService;
import app.services.MatchService;
import app.services.StandingService;
import app.services.TeamService;
import app.utils.AlertUtil;
import app.utils.SessionManager;
import app.utils.ValidationUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class MatchController {
    @FXML protected TableView<MatchResponseDto> table;
    @FXML protected TableColumn<MatchResponseDto, Integer> idColumn;
    @FXML protected TableColumn<MatchResponseDto, String> leagueColumn;
    @FXML protected TableColumn<MatchResponseDto, String> homeColumn;
    @FXML protected TableColumn<MatchResponseDto, String> awayColumn;
    @FXML protected TableColumn<MatchResponseDto, String> scoreColumn;
    @FXML protected TableColumn<MatchResponseDto, MatchStatus> statusColumn;
    @FXML protected TableColumn<MatchResponseDto, LocalDateTime> dateColumn;
    @FXML protected TableColumn<MatchResponseDto, String> stadiumColumn;
    @FXML protected ComboBox<LeagueResponseDto> leagueCombo;
    @FXML protected ComboBox<TeamResponseDto> homeTeamCombo;
    @FXML protected ComboBox<TeamResponseDto> awayTeamCombo;
    @FXML protected DatePicker datePicker;
    @FXML protected TextField timeField;
    @FXML protected TextField homeScoreField;
    @FXML protected TextField awayScoreField;
    @FXML protected ComboBox<MatchStatus> statusCombo;
    @FXML protected TextField stadiumField;

    protected final MatchService matchService = new MatchService();
    protected final LeagueService leagueService = new LeagueService();
    protected final TeamService teamService = new TeamService();
    protected final StandingService standingService = new StandingService();

    @FXML protected void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        leagueColumn.setCellValueFactory(new PropertyValueFactory<>("leagueName"));
        homeColumn.setCellValueFactory(new PropertyValueFactory<>("homeTeamName"));
        awayColumn.setCellValueFactory(new PropertyValueFactory<>("awayTeamName"));
        scoreColumn.setCellValueFactory(new PropertyValueFactory<>("score"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("matchDate"));
        stadiumColumn.setCellValueFactory(new PropertyValueFactory<>("stadium"));
        statusCombo.setItems(FXCollections.observableArrayList(MatchStatus.values()));
        statusCombo.setValue(MatchStatus.SCHEDULED);
        leagueCombo.setItems(FXCollections.observableArrayList(leagueService.getAll()));
        leagueCombo.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> loadTeamsForLeague());
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> fillForm(selected));
        datePicker.setValue(LocalDate.now());
        timeField.setText("18:00");
        homeScoreField.setText("0");
        awayScoreField.setText("0");
        if (!leagueCombo.getItems().isEmpty()) leagueCombo.getSelectionModel().selectFirst();
        loadData();
    }

    @FXML protected void handleAdd() {
        if (!ensureAdmin()) return;
        try {
            MatchRequestDto request = readRequest();
            matchService.create(request);
            standingService.recalculateByLeagueId(request.getLeagueId());
            loadData(); clearForm();
        } catch (Exception e) { AlertUtil.error("Match error", e.getMessage()); }
    }

    @FXML protected void handleUpdate() {
        if (!ensureAdmin()) return;
        MatchResponseDto selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { AlertUtil.warning("Selection", "Select a match first."); return; }
        try {
            MatchRequestDto request = readRequest();
            matchService.update(selected.getId(), request);
            standingService.recalculateByLeagueId(request.getLeagueId());
            loadData(); clearForm();
        } catch (Exception e) { AlertUtil.error("Match error", e.getMessage()); }
    }

    @FXML protected void handleDelete() {
        if (!ensureAdmin()) return;
        MatchResponseDto selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { AlertUtil.warning("Selection", "Select a match first."); return; }
        try {
            matchService.delete(selected.getId());
            standingService.recalculateByLeagueId(selected.getLeagueId());
            loadData(); clearForm();
        } catch (Exception e) { AlertUtil.error("Match error", e.getMessage()); }
    }

    @FXML protected void clearForm() {
        table.getSelectionModel().clearSelection();
        if (!leagueCombo.getItems().isEmpty()) leagueCombo.getSelectionModel().selectFirst();
        datePicker.setValue(LocalDate.now()); timeField.setText("18:00");
        homeScoreField.setText("0"); awayScoreField.setText("0"); statusCombo.setValue(MatchStatus.SCHEDULED); stadiumField.clear();
    }

    protected boolean ensureAdmin() {
        if (!SessionManager.isAdmin()) {
            AlertUtil.warning("Access denied", "Only administrators can use CRUD pages.");
            return false;
        }
        return true;
    }

    protected void loadData() { table.setItems(FXCollections.observableArrayList(matchService.getAll())); }

    protected MatchRequestDto readRequest() {
        LeagueResponseDto league = leagueCombo.getValue();
        TeamResponseDto home = homeTeamCombo.getValue();
        TeamResponseDto away = awayTeamCombo.getValue();
        LocalDate date = datePicker.getValue();
        LocalTime time = LocalTime.parse(timeField.getText().trim());
        return new MatchRequestDto(league == null ? 0 : league.getId(), home == null ? 0 : home.getId(), away == null ? 0 : away.getId(),
                LocalDateTime.of(date, time), ValidationUtil.parseInt(homeScoreField.getText(), "Home score"),
                ValidationUtil.parseInt(awayScoreField.getText(), "Away score"), statusCombo.getValue(), stadiumField.getText());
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

    private void fillForm(MatchResponseDto selected) {
        if (selected == null) return;
        leagueCombo.getItems().stream().filter(l -> l.getId() == selected.getLeagueId()).findFirst().ifPresent(l -> leagueCombo.setValue(l));
        loadTeamsForLeague();
        homeTeamCombo.getItems().stream().filter(t -> t.getId() == selected.getHomeTeamId()).findFirst().ifPresent(t -> homeTeamCombo.setValue(t));
        awayTeamCombo.getItems().stream().filter(t -> t.getId() == selected.getAwayTeamId()).findFirst().ifPresent(t -> awayTeamCombo.setValue(t));
        datePicker.setValue(selected.getMatchDate().toLocalDate());
        timeField.setText(selected.getMatchDate().toLocalTime().toString());
        homeScoreField.setText(String.valueOf(selected.getHomeScore()));
        awayScoreField.setText(String.valueOf(selected.getAwayScore()));
        statusCombo.setValue(selected.getStatus());
        stadiumField.setText(selected.getStadium());
    }
}
