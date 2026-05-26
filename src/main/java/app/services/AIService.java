package app.services;

import app.dto.PredictionDto;
import app.dto.StandingResponseDto;
import app.dto.TeamResponseDto;

import java.util.List;
import java.util.Optional;

public class AIService {
    private final StandingService standingService = new StandingService();

    public PredictionDto predict(int leagueId, TeamResponseDto homeTeam, TeamResponseDto awayTeam) {
        List<StandingResponseDto> standings = standingService.getByLeagueId(leagueId);

        StandingResponseDto homeStanding = findStanding(standings, homeTeam.getId());
        StandingResponseDto awayStanding = findStanding(standings, awayTeam.getId());

        double homePower = teamPower(homeStanding) + 4.0; // home advantage
        double awayPower = teamPower(awayStanding);
        double difference = homePower - awayPower;

        double homeChance = clamp(42 + difference * 2.2, 12, 76);
        double awayChance = clamp(42 - difference * 2.2, 12, 76);
        double drawChance = clamp(100 - homeChance - awayChance, 12, 35);

        double total = homeChance + drawChance + awayChance;
        homeChance = homeChance * 100 / total;
        drawChance = drawChance * 100 / total;
        awayChance = awayChance * 100 / total;

        String winner = homeChance > awayChance && homeChance > drawChance ? homeTeam.getName()
                : awayChance > homeChance && awayChance > drawChance ? awayTeam.getName() : "Draw";

        String reason = buildReason(homeTeam, awayTeam, homeStanding, awayStanding);
        return new PredictionDto(homeTeam.getName(), awayTeam.getName(), winner,
                round(homeChance), round(drawChance), round(awayChance), reason);
    }

    private StandingResponseDto findStanding(List<StandingResponseDto> standings, int teamId) {
        Optional<StandingResponseDto> standing = standings.stream().filter(s -> s.getTeamId() == teamId).findFirst();
        return standing.orElse(null);
    }

    private double teamPower(StandingResponseDto standing) {
        if (standing == null) return 0;
        double pointsPerMatch = standing.getPlayed() == 0 ? 0 : (double) standing.getPoints() / standing.getPlayed();
        return pointsPerMatch * 8
                + standing.getGoalDifference() * 1.3
                + standing.getGoalsFor() * 0.6
                - standing.getGoalsAgainst() * 0.4;
    }

    private String buildReason(TeamResponseDto homeTeam, TeamResponseDto awayTeam,
                               StandingResponseDto homeStanding, StandingResponseDto awayStanding) {
        if (homeStanding == null || awayStanding == null) {
            return "Prediction uses available team data. Add finished matches and recalculate standings for a stronger prediction.";
        }
        return "Based on points, goal difference, goals scored, goals conceded and home advantage. " +
                homeTeam.getName() + " has " + homeStanding.getPoints() + " pts / GD " + homeStanding.getGoalDifference() +
                "; " + awayTeam.getName() + " has " + awayStanding.getPoints() + " pts / GD " + awayStanding.getGoalDifference() + ".";
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    private double round(double value) {
        return Math.round(value * 10.0) / 10.0;
    }
}
