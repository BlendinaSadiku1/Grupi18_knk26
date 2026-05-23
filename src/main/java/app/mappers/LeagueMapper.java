package app.mappers;

import app.models.League;

import java.sql.ResultSet;
import java.sql.SQLException;

public class LeagueMapper implements RowMapper<League> {
    public League map(ResultSet rs) throws SQLException{
        return new League(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("country"),
                rs.getString("season"),
                MapperUtil.toLocalDateTime(rs.getTimestamp("created_at"))
        );
    }

}
