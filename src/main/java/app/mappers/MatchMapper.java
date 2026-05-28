package app.mappers;

import app.enums.MatchStatus;
import app.models.Match;

import java.sql.ResultSet;
import java.sql.SQLException;

public class MatchMapper implements RowMapper<Match> {
    @Override
    public Match map(ResultSet rs) throws SQLException {
        return new Match(
                rs.getInt("id"),
                rs.getInt("league_id"),
                rs.getInt("home_team_id"),
                rs.getInt("away_team_id"),
                MapperUtil.getLocalDateTime(rs, "match_date"),
                rs.getInt("home_score"),
                rs.getInt("away_score"),
                MatchStatus.valueOf(rs.getString("status")),
                rs.getString("stadium")
        );
    }
}
