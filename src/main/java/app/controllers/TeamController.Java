package app.controllers;

import app.dto.LeagueResponseDto;
import app.dto.TeamRequestDto;
import app.dto.TeamResponseDto;
import app.services.LeagueService;
import app.services.TeamService;
import app.utils.AlertUtil;
import app.utils.SessionManager;
import app.utils.ValidationUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class TeamController {
    @FXML protected TableView<TeamResponseDto> table;
    @FXML protected TableColumn<TeamResponseDto, Integer> idColumn;
    @FXML protected TableColumn<TeamResponseDto, String> leagueColumn;
    @FXML protected TableColumn<TeamResponseDto, String> nameColumn;
    @FXML protected TableColumn<TeamResponseDto, String> cityColumn;
    @FXML protected TableColumn<TeamResponseDto, String> coachColumn;
    @FXML protected TableColumn<TeamResponseDto, Integer> foundedColumn;
    @FXML protected ComboBox<LeagueResponseDto> leagueCombo;
    @FXML protected TextField nameField;
    @FXML protected TextField cityField;
    @FXML protected TextField coachField;
    @FXML protected TextField foundedField;

    protected final TeamService teamService = new TeamService();
    protected final LeagueService leagueService = new LeagueService();

    @FXML protected void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        leagueColumn.setCellValueFactory(new PropertyValueFactory<>("leagueName"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        cityColumn.setCellValueFactory(new PropertyValueFactory<>("city"));
        coachColumn.setCellValueFactory(new PropertyValueFactory<>("coach"));
        foundedColumn.setCellValueFactory(new PropertyValueFactory<>("foundedYear"));
        leagueCombo.setItems(FXCollections.observableArrayList(leagueService.getAll()));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> fillForm(selected));
        loadData();
    }

    @FXML protected void handleAdd() {
        if (!ensureAdmin()) return;
        try { teamService.create(readRequest()); loadData(); clearForm(); }
        catch (Exception e) { AlertUtil.error("Team error", e.getMessage()); }
    }

    @FXML protected void handleUpdate() {
        if (!ensureAdmin()) return;
        TeamResponseDto selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { AlertUtil.warning("Selection", "Select a team first."); return; }
        try { teamService.update(selected.getId(), readRequest()); loadData(); clearForm(); }
        catch (Exception e) { AlertUtil.error("Team error", e.getMessage()); }
    }

    @FXML protected void handleDelete() {
        if (!ensureAdmin()) return;
        TeamResponseDto selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { AlertUtil.warning("Selection", "Select a team first."); return; }
        try { teamService.delete(selected.getId()); loadData(); clearForm(); }
        catch (Exception e) { AlertUtil.error("Team error", e.getMessage()); }
    }

    @FXML protected void clearForm() {
        table.getSelectionModel().clearSelection();
        leagueCombo.getSelectionModel().clearSelection();
        nameField.clear(); cityField.clear(); coachField.clear(); foundedField.clear();
    }

    protected boolean ensureAdmin() {
        if (!SessionManager.isAdmin()) {
            AlertUtil.warning("Access denied", "Only administrators can use CRUD pages.");
            return false;
        }
        return true;
    }

    protected void loadData() { table.setItems(FXCollections.observableArrayList(teamService.getAll())); }

    protected TeamRequestDto readRequest() {
        LeagueResponseDto league = leagueCombo.getValue();
        return new TeamRequestDto(league == null ? 0 : league.getId(), nameField.getText(), cityField.getText(), coachField.getText(),
                ValidationUtil.parseInt(foundedField.getText(), "Founded year"));
    }

    private void fillForm(TeamResponseDto selected) {
        if (selected == null) return;
        leagueCombo.getItems().stream().filter(l -> l.getId() == selected.getLeagueId()).findFirst().ifPresent(l -> leagueCombo.setValue(l));
        nameField.setText(selected.getName());
        cityField.setText(selected.getCity());
        coachField.setText(selected.getCoach());
        foundedField.setText(String.valueOf(selected.getFoundedYear()));
    }
}
