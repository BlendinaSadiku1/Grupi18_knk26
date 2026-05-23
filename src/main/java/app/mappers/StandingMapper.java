package app.mappers;

import app.models.Standing;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StandingMapper implements Mapper<Standing> {
    @Override
    public Standing getFromResultSet(ResultSet rs) throws SQLException {
        Standing standing = new Standing();

        standing.setId(rs.getInt("id"));
        standing.setLeagueId(rs.getInt("league_id"));
        standing.setTeamId(rs.getInt("team_id"));
        standing.setPlayed(rs.getInt("played"));
        standing.setWins(rs.getInt("wins"));
        standing.setDraws(rs.getInt("draws"));
        standing.setLosses(rs.getInt("losses"));
        standing.setGoalsFor(rs.getInt("goals_for"));
        standing.setGoalsAgainst(rs.getInt("goals_against"));
        standing.setGoalDifference(rs.getInt("goal_difference"));
        standing.setPoints(rs.getInt("points"));

        return standing;
    }
}
