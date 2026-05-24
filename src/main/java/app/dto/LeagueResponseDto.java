package app.dto;

import java.time.LocalDateTime;

public class LeagueResponseDto {
    private int id;
    private String name;
    private String country;
    private String season;
    private LocalDateTime createdAt;

public LeagueResponseDto(int id, String name, String country, String season, LocalDateTime createdAt) {
    this.id = id;
    this.name = name;
    this.country = country;
    this.season = season;
    this.createdAt = createdAt;
}

public int getId() {
    return id;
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
public LocalDateTime getCreatedAt() {
    return createdAt;
}

@Override
public String toString() {

    return name + " (" + season + ")";
}
}
