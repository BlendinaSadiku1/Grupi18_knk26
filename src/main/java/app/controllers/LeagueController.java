package app.controllers;

import app.dto.LeagueResponseDto;
import app.services.LeagueService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class LeagueController {
    @FXML
    protected TableView<LeagueResponseDto> table;
    @FXML protected TableColumn<LeagueResponseDto, Integer> idColumn;
    @FXML protected TableColumn<LeagueResponseDto, String> nameColumn;
    @FXML protected TableColumn<LeagueResponseDto, String> countryColumn;
    @FXML protected TableColumn<LeagueResponseDto, String> seasonColumn;

    protected final LeagueService leagueService = new LeagueService();

    @FXML
    protected void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        countryColumn.setCellValueFactory(new PropertyValueFactory<>("country"));
        seasonColumn.setCellValueFactory(new PropertyValueFactory<>("season"));

        loadData();
    }
    protected void loadData() {
        table.setItems(FXCollections.observableArrayList(leagueService.getAll()));
    }

}
