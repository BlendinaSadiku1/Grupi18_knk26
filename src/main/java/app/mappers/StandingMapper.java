package app.mappers;

import app.models.Standing;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StandingMapper implements RowMapper<Standing> {
    @Override
    public Standing map(ResultSet rs) throws SQLException {
        String teamName = MapperUtil.hasColumn(rs, "team_name") ? rs.getString("team_name") : "";
        return new Standing(
                rs.getInt("id"),
                rs.getInt("league_id"),
                rs.getInt("team_id"),
                teamName,
                rs.getInt("played"),
                rs.getInt("wins"),
                rs.getInt("draws"),
                rs.getInt("losses"),
                rs.getInt("goals_for"),
                rs.getInt("goals_against"),
                rs.getInt("goal_difference"),
                rs.getInt("points")
        );
    }
}
