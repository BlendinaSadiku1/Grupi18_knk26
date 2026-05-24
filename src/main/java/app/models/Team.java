package app.models;

public class Team {
    private int id;
    private int leagueId;
    private String name;
    private String city;
    private String coach;
    private int foundedYear;

    public Team() {}

    public Team(int id, int leagueId, String name, String city, String coach, int foundedYear) {
        this.id = id;
        this.leagueId = leagueId;
        this.name = name;
        this.city = city;
        this.coach = coach;
        this.foundedYear = foundedYear;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getLeagueId() { return leagueId; }
    public void setLeagueId(int leagueId) { this.leagueId = leagueId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCoach() { return coach; }
    public void setCoach(String coach) { this.coach = coach; }

    public int getFoundedYear() { return foundedYear; }
    public void setFoundedYear(int foundedYear) { this.foundedYear = foundedYear; }
}
