package app.repository;

import app.enums.MatchStatus;
import app.exceptions.DatabaseException;
import app.mappers.MatchMapper;
import app.mappers.RowMapper;
import app.models.Match;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchRepository extends BaseRepository<Match> {
    private final MatchMapper mapper = new MatchMapper();

    @Override protected String tableName() { return "matches"; }
    @Override protected RowMapper<Match> mapper() { return mapper; }

    @Override protected String getInsertQuery() {
        return "INSERT INTO matches(league_id, home_team_id, away_team_id, match_date, home_score, away_score, status, stadium) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override protected String getUpdateQuery() {
        return "UPDATE matches SET league_id = ?, home_team_id = ?, away_team_id = ?, match_date = ?, home_score = ?, away_score = ?, status = ?, stadium = ? WHERE id = ?";
    }

    @Override protected void fillCreateStatement(PreparedStatement statement, Match match) throws SQLException {
        statement.setInt(1, match.getLeagueId());
        statement.setInt(2, match.getHomeTeamId());
        statement.setInt(3, match.getAwayTeamId());
        statement.setTimestamp(4, Timestamp.valueOf(match.getMatchDate()));
        statement.setInt(5, match.getHomeScore());
        statement.setInt(6, match.getAwayScore());
        statement.setString(7, match.getStatus().name());
        statement.setString(8, match.getStadium());
    }

    @Override protected void fillUpdateStatement(PreparedStatement statement, Match match) throws SQLException {
        statement.setInt(1, match.getLeagueId());
        statement.setInt(2, match.getHomeTeamId());
        statement.setInt(3, match.getAwayTeamId());
        statement.setTimestamp(4, Timestamp.valueOf(match.getMatchDate()));
        statement.setInt(5, match.getHomeScore());
        statement.setInt(6, match.getAwayScore());
        statement.setString(7, match.getStatus().name());
        statement.setString(8, match.getStadium());
        statement.setInt(9, match.getId());
    }

    @Override protected void setGeneratedId(Match entity, int id) { entity.setId(id); }
    @Override protected int getEntityId(Match entity) { return entity.getId(); }

    public List<Match> findFinishedByLeagueId(int leagueId) {
        String sql = "SELECT * FROM matches WHERE league_id = ? AND status = ?";
        List<Match> matches = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, leagueId);
            statement.setString(2, MatchStatus.FINISHED.name());
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) matches.add(mapper.map(rs));
            }
            return matches;
        } catch (SQLException e) {
            throw new DatabaseException("Could not load finished matches", e);
        }
    }

    public long countFinished() {
        String sql = "SELECT COUNT(*) FROM matches WHERE status = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, MatchStatus.FINISHED.name());
            try (ResultSet rs = statement.executeQuery()) {
                rs.next();
                return rs.getLong(1);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not count finished matches", e);
        }
    }
}
