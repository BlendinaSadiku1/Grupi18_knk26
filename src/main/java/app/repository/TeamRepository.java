package app.repository;

import app.exceptions.DatabaseException;
import app.mappers.RowMapper;
import app.mappers.TeamMapper;
import app.models.Team;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeamRepository extends BaseRepository<Team> {
    private final TeamMapper mapper = new TeamMapper();

    @Override protected String tableName() { return "teams"; }
    @Override protected RowMapper<Team> mapper() { return mapper; }

    @Override protected String getInsertQuery() {
        return "INSERT INTO teams(league_id, name, city, coach, founded_year) VALUES (?, ?, ?, ?, ?)";
    }

    @Override protected String getUpdateQuery() {
        return "UPDATE teams SET league_id = ?, name = ?, city = ?, coach = ?, founded_year = ? WHERE id = ?";
    }

    @Override protected void fillCreateStatement(PreparedStatement statement, Team team) throws SQLException {
        statement.setInt(1, team.getLeagueId());
        statement.setString(2, team.getName());
        statement.setString(3, team.getCity());
        statement.setString(4, team.getCoach());
        statement.setInt(5, team.getFoundedYear());
    }

    @Override protected void fillUpdateStatement(PreparedStatement statement, Team team) throws SQLException {
        statement.setInt(1, team.getLeagueId());
        statement.setString(2, team.getName());
        statement.setString(3, team.getCity());
        statement.setString(4, team.getCoach());
        statement.setInt(5, team.getFoundedYear());
        statement.setInt(6, team.getId());
    }

    @Override protected void setGeneratedId(Team entity, int id) { entity.setId(id); }
    @Override protected int getEntityId(Team entity) { return entity.getId(); }

    public List<Team> findByLeagueId(int leagueId) {
        String sql = "SELECT * FROM teams WHERE league_id = ? ORDER BY name";
        List<Team> teams = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, leagueId);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) teams.add(mapper.map(rs));
            }
            return teams;
        } catch (SQLException e) {
            throw new DatabaseException("Could not load teams by league", e);
        }
    }
}
