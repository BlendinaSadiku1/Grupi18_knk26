package app.services;

import app.dto.StatisticsDto;
import app.enums.MatchStatus;
import app.models.Match;
import app.models.Standing;
import app.models.Team;
import app.repository.*;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DashboardService {
    private final LeagueRepository leagueRepository = new LeagueRepository();
    private final TeamRepository teamRepository = new TeamRepository();
    private final PlayerRepository playerRepository = new PlayerRepository();
    private final MatchRepository matchRepository = new MatchRepository();
    private final UserRepository userRepository = new UserRepository();
    private final StandingRepository standingRepository = new StandingRepository();
    private final StandingService standingService = new StandingService();

    public StatisticsDto getStatistics() {
        List<Match> matches = matchRepository.findAll();
        long finishedMatches = matches.stream().filter(match -> match.getStatus() == MatchStatus.FINISHED).count();
        long scheduledMatches = matches.stream().filter(match -> match.getStatus() == MatchStatus.SCHEDULED).count();
        long totalGoals = matches.stream()
                .filter(match -> match.getStatus() == MatchStatus.FINISHED)
                .mapToLong(match -> match.getHomeScore() + match.getAwayScore())
                .sum();
        double averageGoals = finishedMatches == 0 ? 0.0 : (double) totalGoals / finishedMatches;

        return new StatisticsDto(
                leagueRepository.count(),
                teamRepository.count(),
                playerRepository.count(),
                matches.size(),
                finishedMatches,
                scheduledMatches,
                userRepository.count(),
                totalGoals,
                roundOneDecimal(averageGoals)
        );
    }

    public void recalculateAllStandings() {
        leagueRepository.findAll().forEach(league -> standingService.recalculateByLeagueId(league.getId()));
    }

    public Map<String, Number> getTopTeamsByPoints(int limit) {
        return standingRepository.findAll().stream()
                .sorted(Comparator.comparingInt(Standing::getPoints).reversed()
                        .thenComparing(Comparator.comparingInt(Standing::getGoalDifference).reversed())
                        .thenComparing(Comparator.comparingInt(Standing::getGoalsFor).reversed()))
                .limit(limit)
                .collect(Collectors.toMap(
                        Standing::getTeamName,
                        Standing::getPoints,
                        (oldValue, newValue) -> oldValue,
                        LinkedHashMap::new
                ));
    }

    public Map<String, Number> getGoalsForByTeam(int limit) {
        return standingRepository.findAll().stream()
                .sorted(Comparator.comparingInt(Standing::getGoalsFor).reversed())
                .limit(limit)
                .collect(Collectors.toMap(
                        Standing::getTeamName,
                        Standing::getGoalsFor,
                        (oldValue, newValue) -> oldValue,
                        LinkedHashMap::new
                ));
    }

    public Map<String, Number> getMatchStatusDistribution() {
        Map<String, Long> grouped = matchRepository.findAll().stream()
                .collect(Collectors.groupingBy(match -> match.getStatus().name(), LinkedHashMap::new, Collectors.counting()));

        Map<String, Number> result = new LinkedHashMap<>();
        for (MatchStatus status : MatchStatus.values()) {
            long count = grouped.getOrDefault(status.name(), 0L);
            if (count > 0 || status == MatchStatus.FINISHED || status == MatchStatus.SCHEDULED) {
                result.put(status.name(), count);
            }
        }
        return result;
    }

    public Map<String, Number> getMatchesPerMonth() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM yyyy");
        Map<YearMonth, Long> grouped = matchRepository.findAll().stream()
                .filter(match -> match.getMatchDate() != null)
                .collect(Collectors.groupingBy(match -> YearMonth.from(match.getMatchDate()), TreeMap::new, Collectors.counting()));

        Map<String, Number> result = new LinkedHashMap<>();
        grouped.forEach((month, total) -> result.put(month.format(formatter), total));
        return result;
    }
    public List<String> getBusinessInsights() {
        List<Standing> standings = standingRepository.findAll();
        List<Match> matches = matchRepository.findAll();
        Map<Integer, Team> teamsById = teamRepository.findAll().stream()
                .collect(Collectors.toMap(Team::getId, Function.identity(), (first, second) -> first));

        List<String> insights = new ArrayList<>();
        if (standings.isEmpty()) {
            insights.add("No standings data yet. Recalculate standings after adding finished matches.");
            return insights;
        }

        standings.stream().max(Comparator.comparingInt(Standing::getGoalsFor)).ifPresent(team ->
                insights.add("Best attack: " + team.getTeamName() + " with " + team.getGoalsFor() + " goals scored."));

        standings.stream().filter(team -> team.getPlayed() > 0).min(Comparator.comparingInt(Standing::getGoalsAgainst)).ifPresent(team ->
                insights.add("Best defense: " + team.getTeamName() + " with only " + team.getGoalsAgainst() + " goals conceded."));

        standings.stream().filter(team -> team.getPlayed() > 0)
                .max(Comparator.comparingDouble(team -> (double) team.getPoints() / team.getPlayed()))
                .ifPresent(team -> insights.add("Strongest form: " + team.getTeamName() + " averages " +
                        roundOneDecimal((double) team.getPoints() / team.getPlayed()) + " points per match."));

        matches.stream()
                .filter(match -> match.getStatus() == MatchStatus.FINISHED)
                .max(Comparator.comparingInt(match -> match.getHomeScore() + match.getAwayScore()))
                .ifPresent(match -> {
                    String homeTeam = teamName(teamsById, match.getHomeTeamId());
                    String awayTeam = teamName(teamsById, match.getAwayTeamId());
                    insights.add("Highest scoring match: " + homeTeam + " " + match.getHomeScore() + " - " +
                            match.getAwayScore() + " " + awayTeam + ".");
                });

        StatisticsDto stats = getStatistics();
        insights.add("BI summary: " + stats.getAverageGoalsPerFinishedMatch() +
                " average goals per finished match, useful for comparing league entertainment value.");
        return insights;
    }

    private String teamName(Map<Integer, Team> teamsById, int teamId) {
        Team team = teamsById.get(teamId);
        return team == null ? "Team " + teamId : team.getName();
    }

    private double roundOneDecimal(double value) {
        return Math.round(value * 10.0) / 10.0;
    }
}
