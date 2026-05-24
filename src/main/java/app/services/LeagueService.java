package app.services;

import app.dto.LeagueRequestDto;
import app.dto.LeagueResponseDto;
import app.models.League;
import app.repository.LeagueRepository;
import app.utils.ValidationUtil;

import java.util.List;

public class LeagueService {
    private final LeagueRepository leagueRepository= new LeagueRepository();

    public List<LeagueResponseDto> getAll(){
        return leagueRepository.findAll().stream().map(this::toResponse).toList();
    }
    public LeagueResponseDto create(LeagueRequestDto request){
        validate(request);
        League league = new League();
        league.setName(request.getName().trim());
        league.setCountry(request.getCountry().trim());
        league.setSeason(request.getSeason().trim());
        return toResponse(leagueRepository.create(league));
    }
    public boolean update(int id, LeagueRequestDto request){
        validate(request);
        League league = new League();
        league.setId(id);
        league.setName(request.getName().trim());
        league.setCountry(request.getCountry().trim());
        league.setSeason(request.getSeason().trim());
        return leagueRepository.update(league);
    }
    public boolean delete(int id){
        return leagueRepository.deleteById(id);
    }
    private void validate(LeagueRequestDto request){
        ValidationUtil.requireText(request.getName(), "League name");
        ValidationUtil.requireText(request.getCountry(), "Country");
        ValidationUtil.requireText(request.getSeason(), "Season");
    }
    private LeagueResponseDto toResponse(League league){
        return new LeagueResponseDto(league.getId(), league.getName(), league.getCountry(), league.getSeason(), league.getCreatedAt());
    }
}
