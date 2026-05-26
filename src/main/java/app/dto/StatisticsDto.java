package app.dto;

public class StatisticsDto {
    private final long totalLeagues;
    private final long totalTeams;
    private final long totalPlayers;
    private final long totalMatches;
    private final long finishedMatches;
    private final long scheduledMatches;
    private final long totalUsers;
    private final long totalGoals;
    private final double averageGoalsPerFinishedMatch;

    public StatisticsDto(long totalLeagues, long totalTeams, long totalPlayers, long totalMatches,
                         long finishedMatches, long scheduledMatches, long totalUsers,
                         long totalGoals, double averageGoalsPerFinishedMatch) {
        this.totalLeagues = totalLeagues;
        this.totalTeams = totalTeams;
        this.totalPlayers = totalPlayers;
        this.totalMatches = totalMatches;
        this.finishedMatches = finishedMatches;
        this.scheduledMatches = scheduledMatches;
        this.totalUsers = totalUsers;
        this.totalGoals = totalGoals;
        this.averageGoalsPerFinishedMatch = averageGoalsPerFinishedMatch;
    }

    public long getTotalLeagues() { return totalLeagues; }
    public long getTotalTeams() { return totalTeams; }
    public long getTotalPlayers() { return totalPlayers; }
    public long getTotalMatches() { return totalMatches; }
    public long getFinishedMatches() { return finishedMatches; }
    public long getScheduledMatches() { return scheduledMatches; }
    public long getTotalUsers() { return totalUsers; }
    public long getTotalGoals() { return totalGoals; }
    public double getAverageGoalsPerFinishedMatch() { return averageGoalsPerFinishedMatch; }
}
