package app.services;

import app.dto.PlayerRequestDto;
import app.dto.PlayerResponseDto;
import app.models.Player;
import app.models.Team;
import app.repository.PlayerRepository;
import app.repository.TeamRepository;
import app.utils.ValidationUtil;

import java.util.List;

public class PlayerService {
    private final PlayerRepository playerRepository = new PlayerRepository();
    private final TeamRepository teamRepository = new TeamRepository();

    public List<PlayerResponseDto> getAll() {
        return playerRepository.findAll().stream().map(this::toResponse).toList();
    }

    public PlayerResponseDto create(PlayerRequestDto request) {
        validate(request);
        Player player = new Player(0, request.getTeamId(), request.getFirstName().trim(), request.getLastName().trim(),
                request.getPosition().trim(), request.getShirtNumber(), request.getNationality().trim(), request.getAge());
        return toResponse(playerRepository.create(player));
    }

    public boolean update(int id, PlayerRequestDto request) {
        validate(request);
        Player player = new Player(id, request.getTeamId(), request.getFirstName().trim(), request.getLastName().trim(),
                request.getPosition().trim(), request.getShirtNumber(), request.getNationality().trim(), request.getAge());
        return playerRepository.update(player);
    }

    public boolean delete(int id) {
        return playerRepository.deleteById(id);
    }

    private void validate(PlayerRequestDto request) {
        ValidationUtil.requirePositive(request.getTeamId(), "Team");
        ValidationUtil.requireText(request.getFirstName(), "First name");
        ValidationUtil.requireText(request.getLastName(), "Last name");
        ValidationUtil.requireText(request.getPosition(), "Position");
        ValidationUtil.requirePositive(request.getShirtNumber(), "Shirt number");
        ValidationUtil.requireText(request.getNationality(), "Nationality");
        ValidationUtil.requirePositive(request.getAge(), "Age");
    }

    private PlayerResponseDto toResponse(Player player) {
        String teamName = teamRepository.findById(player.getTeamId()).map(Team::getName).orElse("Unknown");
        return new PlayerResponseDto(player.getId(), player.getTeamId(), teamName, player.getFirstName(), player.getLastName(),
                player.getPosition(), player.getShirtNumber(), player.getNationality(), player.getAge());
    }
}
