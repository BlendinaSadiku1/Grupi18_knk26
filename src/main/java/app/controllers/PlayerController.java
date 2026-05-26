package app.controllers;

import app.dto.PlayerRequestDto;
import app.dto.PlayerResponseDto;
import app.dto.TeamResponseDto;
import app.services.PlayerService;
import app.services.TeamService;
import app.utils.AlertUtil;
import app.utils.SessionManager;
import app.utils.ValidationUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PlayerController {
    @FXML protected TableView<PlayerResponseDto> table;
    @FXML protected TableColumn<PlayerResponseDto, Integer> idColumn;
    @FXML protected TableColumn<PlayerResponseDto, String> teamColumn;
    @FXML protected TableColumn<PlayerResponseDto, String> fullNameColumn;
    @FXML protected TableColumn<PlayerResponseDto, String> positionColumn;
    @FXML protected TableColumn<PlayerResponseDto, Integer> shirtColumn;
    @FXML protected TableColumn<PlayerResponseDto, String> nationalityColumn;
    @FXML protected TableColumn<PlayerResponseDto, Integer> ageColumn;
    @FXML protected ComboBox<TeamResponseDto> teamCombo;
    @FXML protected TextField firstNameField;
    @FXML protected TextField lastNameField;
    @FXML protected TextField positionField;
    @FXML protected TextField shirtField;
    @FXML protected TextField nationalityField;
    @FXML protected TextField ageField;

    protected final PlayerService playerService = new PlayerService();
    protected final TeamService teamService = new TeamService();

    @FXML protected void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        teamColumn.setCellValueFactory(new PropertyValueFactory<>("teamName"));
        fullNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        positionColumn.setCellValueFactory(new PropertyValueFactory<>("position"));
        shirtColumn.setCellValueFactory(new PropertyValueFactory<>("shirtNumber"));
        nationalityColumn.setCellValueFactory(new PropertyValueFactory<>("nationality"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        teamCombo.setItems(FXCollections.observableArrayList(teamService.getAll()));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> fillForm(selected));
        loadData();
    }

    @FXML protected void handleAdd() {
        if (!ensureAdmin()) return;
        try { playerService.create(readRequest()); loadData(); clearForm(); }
        catch (Exception e) { AlertUtil.error("Player error", e.getMessage()); }
    }

    @FXML protected void handleUpdate() {
        if (!ensureAdmin()) return;
        PlayerResponseDto selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { AlertUtil.warning("Selection", "Select a player first."); return; }
        try { playerService.update(selected.getId(), readRequest()); loadData(); clearForm(); }
        catch (Exception e) { AlertUtil.error("Player error", e.getMessage()); }
    }

    @FXML protected void handleDelete() {
        if (!ensureAdmin()) return;
        PlayerResponseDto selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { AlertUtil.warning("Selection", "Select a player first."); return; }
        try { playerService.delete(selected.getId()); loadData(); clearForm(); }
        catch (Exception e) { AlertUtil.error("Player error", e.getMessage()); }
    }

    @FXML protected void clearForm() {
        table.getSelectionModel().clearSelection();
        teamCombo.getSelectionModel().clearSelection();
        firstNameField.clear(); lastNameField.clear(); positionField.clear(); shirtField.clear(); nationalityField.clear(); ageField.clear();
    }

    protected boolean ensureAdmin() {
        if (!SessionManager.isAdmin()) {
            AlertUtil.warning("Access denied", "Only administrators can use CRUD pages.");
            return false;
        }
        return true;
    }

    protected void loadData() { table.setItems(FXCollections.observableArrayList(playerService.getAll())); }

    protected PlayerRequestDto readRequest() {
        TeamResponseDto team = teamCombo.getValue();
        return new PlayerRequestDto(team == null ? 0 : team.getId(), firstNameField.getText(), lastNameField.getText(),
                positionField.getText(), ValidationUtil.parseInt(shirtField.getText(), "Shirt number"),
                nationalityField.getText(), ValidationUtil.parseInt(ageField.getText(), "Age"));
    }

    private void fillForm(PlayerResponseDto selected) {
        if (selected == null) return;
        teamCombo.getItems().stream().filter(t -> t.getId() == selected.getTeamId()).findFirst().ifPresent(t -> teamCombo.setValue(t));
        firstNameField.setText(selected.getFirstName());
        lastNameField.setText(selected.getLastName());
        positionField.setText(selected.getPosition());
        shirtField.setText(String.valueOf(selected.getShirtNumber()));
        nationalityField.setText(selected.getNationality());
        ageField.setText(String.valueOf(selected.getAge()));
    }
}
