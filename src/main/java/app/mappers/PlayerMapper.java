package app.mappers;

import app.models.Player;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PlayerMapper implements RowMapper<Player> {
    @Override
    public Player map(ResultSet rs) throws SQLException {
        return new Player(
                rs.getInt("id"),
                rs.getInt("team_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("position"),
                rs.getInt("shirt_number"),
                rs.getString("nationality"),
                rs.getInt("age")
        );
    }
}
