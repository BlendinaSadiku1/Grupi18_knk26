package app.controllers;

import app.dto.LeagueResponseDto;
import app.services.LeagueService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import app.dto.LeagueRequestDto;
import javafx.scene.control.TextField;
import app.utils.AlertUtil;
import app.utils.SessionManager;

public class LeagueController {
    @FXML
    protected TableView<LeagueResponseDto> table;
    @FXML protected TableColumn<LeagueResponseDto, Integer> idColumn;
    @FXML protected TableColumn<LeagueResponseDto, String> nameColumn;
    @FXML protected TableColumn<LeagueResponseDto, String> countryColumn;
    @FXML protected TableColumn<LeagueResponseDto, String> seasonColumn;
    @FXML protected TextField nameField;
    @FXML protected TextField countryField;
    @FXML protected TextField seasonField;

    protected final LeagueService leagueService = new LeagueService();

    @FXML
    protected void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        countryColumn.setCellValueFactory(new PropertyValueFactory<>("country"));
        seasonColumn.setCellValueFactory(new PropertyValueFactory<>("season"));

        table.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, old, selected) -> fillForm(selected));

        loadData();
    }
    @FXML
    protected void handleAdd() {
        if (!ensureAdmin()) return;

        try {
            leagueService.create(readRequest());
            loadData();
            clearForm();
        } catch (Exception e) {
            AlertUtil.error("League error", e.getMessage());
        }
    }

    @FXML
    protected void handleUpdate() {
        if (!ensureAdmin()) return;

        LeagueResponseDto selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            AlertUtil.warning("Selection", "Select a league first.");
            return;
        }

        try {
            leagueService.update(selected.getId(), readRequest());
            loadData();
            clearForm();
        } catch (Exception e) {
            AlertUtil.error("League error", e.getMessage());
        }
    }

    @FXML
    protected void handleDelete() {
        if (!ensureAdmin()) return;

        LeagueResponseDto selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            AlertUtil.warning("Selection", "Select a league first.");
            return;
        }

        try {
            leagueService.delete(selected.getId());
            loadData();
            clearForm();
        } catch (Exception e) {
            AlertUtil.error("League error", e.getMessage());
        }
    }
    @FXML
    protected void clearForm() {
        table.getSelectionModel().clearSelection();

        nameField.clear();
        countryField.clear();
        seasonField.clear();
    }
    protected boolean ensureAdmin() {
        if (!SessionManager.isAdmin()) {
            AlertUtil.warning("Access denied", "Only administrators can use CRUD pages.");
            return false;
        }

        return true;
    }

    protected LeagueRequestDto readRequest() {
        return new LeagueRequestDto(
                nameField.getText(),
                countryField.getText(),
                seasonField.getText()
        );
    }

    private void fillForm(LeagueResponseDto selected) {
        if (selected == null) return;

        nameField.setText(selected.getName());
        countryField.setText(selected.getCountry());
        seasonField.setText(selected.getSeason());
    }

    protected void loadData() {
        table.setItems(FXCollections.observableArrayList(leagueService.getAll()));
    }

}
