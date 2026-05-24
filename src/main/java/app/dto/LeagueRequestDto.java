package app.dto;

public class LeagueRequestDto {
    private String name;
    private String country;
    private String season;

    public LeagueRequestDto(String name, String country, String season) {
        this.name = name;
        this.country = country;
        this.season = season;
    }

    public String getName() {
        return name;
    }
    public String getCountry() {
        return country;
    }
    public String getSeason() {
        return season;
    }
}