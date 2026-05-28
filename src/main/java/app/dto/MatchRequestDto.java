package app.dto;

import app.enums.MatchStatus;
import java.time.LocalDateTime;

public class MatchRequestDto {
    private int leagueId;
    private int homeTeamId;
    private int awayTeamId;
    private LocalDateTime matchDate;
    private int homeScore;
    private int awayScore;
    private MatchStatus status;
    private String stadium;

    public MatchRequestDto(int leagueId, int homeTeamId, int awayTeamId, LocalDateTime matchDate,
                           int homeScore, int awayScore, MatchStatus status, String stadium) {
        this.leagueId = leagueId;
        this.homeTeamId = homeTeamId;
        this.awayTeamId = awayTeamId;
        this.matchDate = matchDate;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.status = status;
        this.stadium = stadium;
    }

    public int getLeagueId() { return leagueId; }
    public int getHomeTeamId() { return homeTeamId; }
    public int getAwayTeamId() { return awayTeamId; }
    public LocalDateTime getMatchDate() { return matchDate; }
    public int getHomeScore() { return homeScore; }
    public int getAwayScore() { return awayScore; }
    public MatchStatus getStatus() { return status; }
    public String getStadium() { return stadium; }
}
