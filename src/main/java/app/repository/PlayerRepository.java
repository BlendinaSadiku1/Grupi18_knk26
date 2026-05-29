package app.repository;

import app.mappers.PlayerMapper;
import app.mappers.RowMapper;
import app.models.Player;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PlayerRepository extends BaseRepository<Player> {
    private final PlayerMapper mapper = new PlayerMapper();

    @Override protected String tableName() { return "players"; }
    @Override protected RowMapper<Player> mapper() { return mapper; }

    @Override protected String getInsertQuery() {
        return "INSERT INTO players(team_id, first_name, last_name, position, shirt_number, nationality, age) VALUES (?, ?, ?, ?, ?, ?, ?)";
    }

    @Override protected String getUpdateQuery() {
        return "UPDATE players SET team_id = ?, first_name = ?, last_name = ?, position = ?, shirt_number = ?, nationality = ?, age = ? WHERE id = ?";
    }

    @Override protected void fillCreateStatement(PreparedStatement statement, Player player) throws SQLException {
        statement.setInt(1, player.getTeamId());
        statement.setString(2, player.getFirstName());
        statement.setString(3, player.getLastName());
        statement.setString(4, player.getPosition());
        statement.setInt(5, player.getShirtNumber());
        statement.setString(6, player.getNationality());
        statement.setInt(7, player.getAge());
    }

    @Override protected void fillUpdateStatement(PreparedStatement statement, Player player) throws SQLException {
        statement.setInt(1, player.getTeamId());
        statement.setString(2, player.getFirstName());
        statement.setString(3, player.getLastName());
        statement.setString(4, player.getPosition());
        statement.setInt(5, player.getShirtNumber());
        statement.setString(6, player.getNationality());
        statement.setInt(7, player.getAge());
        statement.setInt(8, player.getId());
    }

    @Override protected void setGeneratedId(Player entity, int id) { entity.setId(id); }
    @Override protected int getEntityId(Player entity) { return entity.getId(); }
}
