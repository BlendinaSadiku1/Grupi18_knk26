package app.services;

import app.dto.TeamRequestDto;
import app.dto.TeamResponseDto;
import app.models.League;
import app.models.Team;
import app.repository.LeagueRepository;
import app.repository.TeamRepository;
import app.utils.ValidationUtil;

import java.util.List;

public class TeamService {
    private final TeamRepository teamRepository = new TeamRepository();
    private final LeagueRepository leagueRepository = new LeagueRepository();

    public List<TeamResponseDto> getAll() {
        return teamRepository.findAll().stream().map(this::toResponse).toList();
    }

    public List<TeamResponseDto> getByLeagueId(int leagueId) {
        return teamRepository.findByLeagueId(leagueId).stream().map(this::toResponse).toList();
    }

    public TeamResponseDto create(TeamRequestDto request) {
        validate(request);
        Team team = new Team(0, request.getLeagueId(), request.getName().trim(), request.getCity().trim(), request.getCoach().trim(), request.getFoundedYear());
        return toResponse(teamRepository.create(team));
    }

    public boolean update(int id, TeamRequestDto request) {
        validate(request);
        Team team = new Team(id, request.getLeagueId(), request.getName().trim(), request.getCity().trim(), request.getCoach().trim(), request.getFoundedYear());
        return teamRepository.update(team);
    }

    public boolean delete(int id) {
        return teamRepository.deleteById(id);
    }

    private void validate(TeamRequestDto request) {
        ValidationUtil.requirePositive(request.getLeagueId(), "League");
        ValidationUtil.requireText(request.getName(), "Team name");
        ValidationUtil.requireText(request.getCity(), "City");
        ValidationUtil.requireText(request.getCoach(), "Coach");
        ValidationUtil.requirePositive(request.getFoundedYear(), "Founded year");
    }

    private TeamResponseDto toResponse(Team team) {
        String leagueName = leagueRepository.findById(team.getLeagueId()).map(League::getName).orElse("Unknown");
        return new TeamResponseDto(team.getId(), team.getLeagueId(), leagueName, team.getName(), team.getCity(), team.getCoach(), team.getFoundedYear());
    }
}
