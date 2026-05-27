package app.services;

import app.dto.MatchRequestDto;
import app.dto.MatchResponseDto;
import app.models.League;
import app.models.Match;
import app.models.Team;
import app.repository.LeagueRepository;
import app.repository.MatchRepository;
import app.repository.TeamRepository;
import app.utils.ValidationUtil;

import java.util.List;

public class MatchService {
    private final MatchRepository matchRepository = new MatchRepository();
    private final TeamRepository teamRepository = new TeamRepository();
    private final LeagueRepository leagueRepository = new LeagueRepository();

    public List<MatchResponseDto> getAll() {
        return matchRepository.findAll().stream().map(this::toResponse).toList();
    }

    public MatchResponseDto create(MatchRequestDto request) {
        validate(request);
        Match match = new Match(0, request.getLeagueId(), request.getHomeTeamId(), request.getAwayTeamId(),
                request.getMatchDate(), request.getHomeScore(), request.getAwayScore(), request.getStatus(), request.getStadium().trim());
        return toResponse(matchRepository.create(match));
    }

    public boolean update(int id, MatchRequestDto request) {
        validate(request);
        Match match = new Match(id, request.getLeagueId(), request.getHomeTeamId(), request.getAwayTeamId(),
                request.getMatchDate(), request.getHomeScore(), request.getAwayScore(), request.getStatus(), request.getStadium().trim());
        return matchRepository.update(match);
    }

    public boolean delete(int id) {
        return matchRepository.deleteById(id);
    }

    private void validate(MatchRequestDto request) {
        ValidationUtil.requirePositive(request.getLeagueId(), "League");
        ValidationUtil.requirePositive(request.getHomeTeamId(), "Home team");
        ValidationUtil.requirePositive(request.getAwayTeamId(), "Away team");
        if (request.getHomeTeamId() == request.getAwayTeamId()) {
            throw new app.exceptions.InvalidInputException("Home team and away team must be different.");
        }
        if (request.getMatchDate() == null) {
            throw new app.exceptions.InvalidInputException("Match date is required.");
        }
        ValidationUtil.requireNonNegative(request.getHomeScore(), "Home score");
        ValidationUtil.requireNonNegative(request.getAwayScore(), "Away score");
        if (request.getStatus() == null) {
            throw new app.exceptions.InvalidInputException("Match status is required.");
        }
        ValidationUtil.requireText(request.getStadium(), "Stadium");
    }

    private MatchResponseDto toResponse(Match match) {
        String leagueName = leagueRepository.findById(match.getLeagueId()).map(League::getName).orElse("Unknown");
        String homeName = teamRepository.findById(match.getHomeTeamId()).map(Team::getName).orElse("Unknown");
        String awayName = teamRepository.findById(match.getAwayTeamId()).map(Team::getName).orElse("Unknown");
        return new MatchResponseDto(match.getId(), match.getLeagueId(), leagueName, match.getHomeTeamId(), homeName,
                match.getAwayTeamId(), awayName, match.getMatchDate(), match.getHomeScore(), match.getAwayScore(), match.getStatus(), match.getStadium());
    }
}
