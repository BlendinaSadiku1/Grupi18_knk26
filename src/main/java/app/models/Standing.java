package app.models;

public class Standing {
    private int id;
    private int teamId;
    private int leagueId;
    private int played;
    private int wins;
    private int draws;
    private int losses;
    private int goalsFor;
    private int goalsAgainst;
    private int goalDifference;
    private int points;

    public Standing(){

    }

    public Standing(int id, int teamId, int leagueId, int played, int wins, int draws, int losses, int goalsFor, int goalsAgainst, int goalDifference, int points) {
        this.id = id;
        this.teamId = teamId;
        this.leagueId = leagueId;
        this.played = played;
        this.wins = wins;
        this.draws = draws;
        this.losses = losses;
        this.goalsFor = goalsFor;
        this.goalsAgainst = goalsAgainst;
        this.goalDifference = goalDifference;
        this.points = points;
    }

    public int getId() {
        return id;
    }

    public int getTeamId() {
        return teamId;
    }

    public int getLeagueId() {
        return leagueId;
    }

    public int getPlayed() {
        return played;
    }

    public int getWins() {
        return wins;
    }

    public int getDraws() {
        return draws;
    }

    public int getLosses() {
        return losses;
    }

    public int getGoalsFor() {
        return goalsFor;
    }

    public int getGoalsAgainst() {
        return goalsAgainst;
    }

    public int getGoalDifference() {
        return goalDifference;
    }

    public int getPoints() {
        return points;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setLeagueId(int leagueId) {
        this.leagueId = leagueId;
    }
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }
    public void setPlayed(int played) {
        this.played = played;
    }
    public void setWins(int wins) {
        this.wins = wins;
    }
    public void setDraws(int draws) {
        this.draws = draws;
    }
    public void setLosses(int losses) {
        this.losses = losses;
    }
    public void setGoalsFor(int goalsFor) {
        this.goalsFor = goalsFor;
    }
    public void setGoalsAgainst(int goalsAgainst) {
        this.goalsAgainst = goalsAgainst;
    }
    public void setGoalDifference(int goalDifference) {
        this.goalDifference = goalDifference;
    }
    public void setPoints(int points) {
        this.points = points; }
}
