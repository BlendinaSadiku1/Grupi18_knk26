package app.services;

import app.dto.StandingResponseDto;
import app.models.Match;
import app.models.Standing;
import app.models.Team;
import app.repository.MatchRepository;
import app.repository.StandingRepository;
import app.repository.TeamRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StandingService {
    private final StandingRepository standingRepository = new StandingRepository();
    private final TeamRepository teamRepository = new TeamRepository();
    private final MatchRepository matchRepository = new MatchRepository();

    public List<StandingResponseDto> getAll() {
        return standingRepository.findAll().stream().map(this::toResponse).toList();
    }

    public List<StandingResponseDto> getByLeagueId(int leagueId) {
        return standingRepository.findByLeagueId(leagueId).stream().map(this::toResponse).toList();
    }

    public void recalculateByLeagueId(int leagueId) {
        List<Team> teams = teamRepository.findByLeagueId(leagueId);
        Map<Integer, Standing> table = new HashMap<>();

        for (Team team : teams) {
            table.put(team.getId(), new Standing(0, leagueId, team.getId(), team.getName(), 0, 0, 0, 0, 0, 0, 0, 0));
        }

        for (Match match : matchRepository.findFinishedByLeagueId(leagueId)) {
            Standing home = table.get(match.getHomeTeamId());
            Standing away = table.get(match.getAwayTeamId());
            if (home == null || away == null) continue;

            home.setPlayed(home.getPlayed() + 1);
            away.setPlayed(away.getPlayed() + 1);

            home.setGoalsFor(home.getGoalsFor() + match.getHomeScore());
            home.setGoalsAgainst(home.getGoalsAgainst() + match.getAwayScore());
            away.setGoalsFor(away.getGoalsFor() + match.getAwayScore());
            away.setGoalsAgainst(away.getGoalsAgainst() + match.getHomeScore());

            if (match.getHomeScore() > match.getAwayScore()) {
                home.setWins(home.getWins() + 1);
                home.setPoints(home.getPoints() + 3);
                away.setLosses(away.getLosses() + 1);
            } else if (match.getHomeScore() < match.getAwayScore()) {
                away.setWins(away.getWins() + 1);
                away.setPoints(away.getPoints() + 3);
                home.setLosses(home.getLosses() + 1);
            } else {
                home.setDraws(home.getDraws() + 1);
                away.setDraws(away.getDraws() + 1);
                home.setPoints(home.getPoints() + 1);
                away.setPoints(away.getPoints() + 1);
            }
        }

        standingRepository.deleteByLeagueId(leagueId);
        for (Standing standing : table.values()) {
            standing.setGoalDifference(standing.getGoalsFor() - standing.getGoalsAgainst());
            standingRepository.create(standing);
        }
    }

    private StandingResponseDto toResponse(Standing s) {
        return new StandingResponseDto(s.getId(), s.getLeagueId(), s.getTeamId(), s.getTeamName(), s.getPlayed(), s.getWins(),
                s.getDraws(), s.getLosses(), s.getGoalsFor(), s.getGoalsAgainst(), s.getGoalDifference(), s.getPoints());
    }
}
