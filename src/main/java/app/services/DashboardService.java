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
