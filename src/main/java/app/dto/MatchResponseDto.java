package app.dto;

import app.enums.MatchStatus;
import java.time.LocalDateTime;

public class MatchResponseDto {
    private int id;
    private int leagueId;
    private String leagueName;
    private int homeTeamId;
    private String homeTeamName;
    private int awayTeamId;
    private String awayTeamName;
    private LocalDateTime matchDate;
    private int homeScore;
    private int awayScore;
    private MatchStatus status;
    private String stadium;

    public MatchResponseDto(int id, int leagueId, String leagueName, int homeTeamId, String homeTeamName,
                            int awayTeamId, String awayTeamName, LocalDateTime matchDate, int homeScore,
                            int awayScore, MatchStatus status, String stadium) {
        this.id = id;
        this.leagueId = leagueId;
        this.leagueName = leagueName;
        this.homeTeamId = homeTeamId;
        this.homeTeamName = homeTeamName;
        this.awayTeamId = awayTeamId;
        this.awayTeamName = awayTeamName;
        this.matchDate = matchDate;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.status = status;
        this.stadium = stadium;
    }

    public int getId() { return id; }
    public int getLeagueId() { return leagueId; }
    public String getLeagueName() { return leagueName; }
    public int getHomeTeamId() { return homeTeamId; }
    public String getHomeTeamName() { return homeTeamName; }
    public int getAwayTeamId() { return awayTeamId; }
    public String getAwayTeamName() { return awayTeamName; }
    public LocalDateTime getMatchDate() { return matchDate; }
    public int getHomeScore() { return homeScore; }
    public int getAwayScore() { return awayScore; }
    public String getScore() { return homeScore + " - " + awayScore; }
    public MatchStatus getStatus() { return status; }
    public String getStadium() { return stadium; }
}
