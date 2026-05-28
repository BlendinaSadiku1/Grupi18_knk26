package app.repository;

import app.exceptions.DatabaseException;
import app.mappers.RowMapper;
import app.mappers.StandingMapper;
import app.models.Standing;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StandingRepository extends BaseRepository<Standing> {
    private final StandingMapper mapper = new StandingMapper();

    @Override protected String tableName() { return "standings"; }
    @Override protected RowMapper<Standing> mapper() { return mapper; }

    @Override protected String getInsertQuery() {
        return "INSERT INTO standings(league_id, team_id, played, wins, draws, losses, goals_for, goals_against, goal_difference, points) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override protected String getUpdateQuery() {
        return "UPDATE standings SET league_id = ?, team_id = ?, played = ?, wins = ?, draws = ?, losses = ?, goals_for = ?, goals_against = ?, goal_difference = ?, points = ? WHERE id = ?";
    }

    @Override protected void fillCreateStatement(PreparedStatement statement, Standing s) throws SQLException {
        statement.setInt(1, s.getLeagueId());
        statement.setInt(2, s.getTeamId());
        statement.setInt(3, s.getPlayed());
        statement.setInt(4, s.getWins());
        statement.setInt(5, s.getDraws());
        statement.setInt(6, s.getLosses());
        statement.setInt(7, s.getGoalsFor());
        statement.setInt(8, s.getGoalsAgainst());
        statement.setInt(9, s.getGoalDifference());
        statement.setInt(10, s.getPoints());
    }

    @Override protected void fillUpdateStatement(PreparedStatement statement, Standing s) throws SQLException {
        statement.setInt(1, s.getLeagueId());
        statement.setInt(2, s.getTeamId());
        statement.setInt(3, s.getPlayed());
        statement.setInt(4, s.getWins());
        statement.setInt(5, s.getDraws());
        statement.setInt(6, s.getLosses());
        statement.setInt(7, s.getGoalsFor());
        statement.setInt(8, s.getGoalsAgainst());
        statement.setInt(9, s.getGoalDifference());
        statement.setInt(10, s.getPoints());
        statement.setInt(11, s.getId());
    }

    @Override protected void setGeneratedId(Standing entity, int id) { entity.setId(id); }
    @Override protected int getEntityId(Standing entity) { return entity.getId(); }

    @Override
    public List<Standing> findAll() {
        String sql = "SELECT s.*, t.name AS team_name FROM standings s JOIN teams t ON s.team_id = t.id ORDER BY s.points DESC, s.goal_difference DESC, s.goals_for DESC";
        return findBySql(sql);
    }

    public List<Standing> findByLeagueId(int leagueId) {
        String sql = "SELECT s.*, t.name AS team_name FROM standings s JOIN teams t ON s.team_id = t.id WHERE s.league_id = ? ORDER BY s.points DESC, s.goal_difference DESC, s.goals_for DESC";
        List<Standing> standings = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, leagueId);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) standings.add(mapper.map(rs));
            }
            return standings;
        } catch (SQLException e) {
            throw new DatabaseException("Could not load standings", e);
        }
    }

    public boolean deleteByLeagueId(int leagueId) {
        String sql = "DELETE FROM standings WHERE league_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, leagueId);
            statement.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw new DatabaseException("Could not delete league standings", e);
        }
    }

    private List<Standing> findBySql(String sql) {
        List<Standing> standings = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) standings.add(mapper.map(rs));
            return standings;
        } catch (SQLException e) {
            throw new DatabaseException("Could not load standings", e);
        }
    }
}
