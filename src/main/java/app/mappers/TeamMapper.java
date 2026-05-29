package app.mappers;

import app.models.Team;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TeamMapper implements RowMapper<Team> {
    @Override
    public Team map(ResultSet rs) throws SQLException {
        return new Team(
                rs.getInt("id"),
                rs.getInt("league_id"),
                rs.getString("name"),
                rs.getString("city"),
                rs.getString("coach"),
                rs.getInt("founded_year")
        );
    }
}
