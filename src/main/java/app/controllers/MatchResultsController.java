package app.controllers;

import app.dto.MatchResponseDto;
import app.enums.MatchStatus;
import app.services.LanguageService;
import app.services.MatchService;
import app.utils.AlertUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDateTime;

/**
 * Read-only match page for normal users.
 * Admin CRUD stays in MatchController/AdminMatchesController.
 */
public class MatchResultsController {
    @FXML private Label titleLabel;
    @FXML private Label infoLabel;
    @FXML private Button refreshButton;
    @FXML private TableView<MatchResponseDto> table;
    @FXML private TableColumn<MatchResponseDto, Integer> idColumn;
    @FXML private TableColumn<MatchResponseDto, String> leagueColumn;
    @FXML private TableColumn<MatchResponseDto, String> homeColumn;
    @FXML private TableColumn<MatchResponseDto, String> awayColumn;
    @FXML private TableColumn<MatchResponseDto, String> scoreColumn;
    @FXML private TableColumn<MatchResponseDto, MatchStatus> statusColumn;
    @FXML private TableColumn<MatchResponseDto, LocalDateTime> dateColumn;
    @FXML private TableColumn<MatchResponseDto, String> stadiumColumn;

    private final MatchService matchService = new MatchService();

    @FXML
    private void initialize() {
        applyTranslations();
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        leagueColumn.setCellValueFactory(new PropertyValueFactory<>("leagueName"));
        homeColumn.setCellValueFactory(new PropertyValueFactory<>("homeTeamName"));
        awayColumn.setCellValueFactory(new PropertyValueFactory<>("awayTeamName"));
        scoreColumn.setCellValueFactory(new PropertyValueFactory<>("score"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("matchDate"));
        stadiumColumn.setCellValueFactory(new PropertyValueFactory<>("stadium"));
        loadData();
    }

    @FXML
    private void refresh() {
        loadData();
    }

    private void loadData() {
        try {
            table.setItems(FXCollections.observableArrayList(matchService.getAll()));
        } catch (Exception e) {
            AlertUtil.error(LanguageService.text("matches.error", "Matches error"), e);
        }
    }

    private void applyTranslations() {
        titleLabel.setText(LanguageService.text("matches"));
        infoLabel.setText(LanguageService.text("matches.public.info"));
        refreshButton.setText(LanguageService.text("refresh"));
        idColumn.setText(LanguageService.text("column.id"));
        leagueColumn.setText(LanguageService.text("leagues"));
        homeColumn.setText(LanguageService.text("match.home"));
        awayColumn.setText(LanguageService.text("match.away"));
        scoreColumn.setText(LanguageService.text("match.score"));
        statusColumn.setText(LanguageService.text("match.status"));
        dateColumn.setText(LanguageService.text("match.date"));
        stadiumColumn.setText(LanguageService.text("match.stadium"));
    }
}
