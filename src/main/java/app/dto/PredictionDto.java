package app.dto;

public class PredictionDto {
    private String homeTeam;
    private String awayTeam;
    private String predictedWinner;
    private double homeWinChance;
    private double drawChance;
    private double awayWinChance;
    private String reason;

    public PredictionDto(String homeTeam, String awayTeam, String predictedWinner,
                         double homeWinChance, double drawChance, double awayWinChance, String reason) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.predictedWinner = predictedWinner;
        this.homeWinChance = homeWinChance;
        this.drawChance = drawChance;
        this.awayWinChance = awayWinChance;
        this.reason = reason;
    }

    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public String getPredictedWinner() { return predictedWinner; }
    public double getHomeWinChance() { return homeWinChance; }
    public double getDrawChance() { return drawChance; }
    public double getAwayWinChance() { return awayWinChance; }
    public String getReason() { return reason; }
}
