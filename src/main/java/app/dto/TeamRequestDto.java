package app.dto;

public class TeamRequestDto {
    private int leagueId;
    private String name;
    private String city;
    private String coach;
    private int foundedYear;

    public TeamRequestDto(int leagueId, String name, String city, String coach, int foundedYear) {
        this.leagueId = leagueId;
        this.name = name;
        this.city = city;
        this.coach = coach;
        this.foundedYear = foundedYear;
    }

    public int getLeagueId() { return leagueId; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public String getCoach() { return coach; }
    public int getFoundedYear() { return foundedYear; }
}
