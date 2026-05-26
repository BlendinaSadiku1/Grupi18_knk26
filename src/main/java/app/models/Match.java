package app.models;

import app.enums.MatchStatus;
import java.time.LocalDateTime;

public class Match {
    private int id;
    private int leagueId;
    private int homeTeamId;
    private int awayTeamId;
    private LocalDateTime matchDate;
    private int homeScore;
    private int awayScore;
    private MatchStatus status;
    private String stadium;

    public Match() {}

    public Match(int id, int leagueId, int homeTeamId, int awayTeamId, LocalDateTime matchDate,
                 int homeScore, int awayScore, MatchStatus status, String stadium) {
        this.id = id;
        this.leagueId = leagueId;
        this.homeTeamId = homeTeamId;
        this.awayTeamId = awayTeamId;
        this.matchDate = matchDate;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.status = status;
        this.stadium = stadium;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getLeagueId() { return leagueId; }
    public void setLeagueId(int leagueId) { this.leagueId = leagueId; }

    public int getHomeTeamId() { return homeTeamId; }
    public void setHomeTeamId(int homeTeamId) { this.homeTeamId = homeTeamId; }

    public int getAwayTeamId() { return awayTeamId; }
    public void setAwayTeamId(int awayTeamId) { this.awayTeamId = awayTeamId; }

    public LocalDateTime getMatchDate() { return matchDate; }
    public void setMatchDate(LocalDateTime matchDate) { this.matchDate = matchDate; }

    public int getHomeScore() { return homeScore; }
    public void setHomeScore(int homeScore) { this.homeScore = homeScore; }

    public int getAwayScore() { return awayScore; }
    public void setAwayScore(int awayScore) { this.awayScore = awayScore; }

    public MatchStatus getStatus() { return status; }
    public void setStatus(MatchStatus status) { this.status = status; }

    public String getStadium() { return stadium; }
    public void setStadium(String stadium) { this.stadium = stadium; }
}
