package app.dto;

public class TeamResponseDto {
    private int id;
    private int leagueId;
    private String leagueName;
    private String name;
    private String city;
    private String coach;
    private int foundedYear;

    public TeamResponseDto(int id, int leagueId, String leagueName, String name, String city, String coach, int foundedYear) {
        this.id = id;
        this.leagueId = leagueId;
        this.leagueName = leagueName;
        this.name = name;
        this.city = city;
        this.coach = coach;
        this.foundedYear = foundedYear;
    }

    public int getId() { return id; }
    public int getLeagueId() { return leagueId; }
    public String getLeagueName() { return leagueName; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public String getCoach() { return coach; }
    public int getFoundedYear() { return foundedYear; }

    @Override
    public String toString() {
        return name;
    }
}
