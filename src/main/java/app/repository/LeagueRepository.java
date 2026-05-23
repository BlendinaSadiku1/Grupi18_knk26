package app.repository;

import app.mappers.LeagueMapper;
import app.mappers.RowMapper;
import app.models.League;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LeagueRepository extends BaseRepository<League> {
    private final LeagueMapper mapper= new LeagueMapper();

    protected  String tableName(){
        return "leagues";
    }
    protected RowMapper<League> mapper(){
        return mapper;
    }
    protected String getInsertQuery(){
        return "INSERT INTO leagues(name, country, season) VALUES (?, ?, ?)";
    }

    @Override
    protected String getUpdateQuery() {
        return "UPDATE leagues SET name = ?, country = ?, season = ? WHERE id = ?";
    }

    protected void fillCreateStatement(PreparedStatement statement, League league) throws SQLException{
        statement.setString(1, league.getName());
        statement.setString(2, league.getCountry());
        statement.setString(3, league.getSeason());
    }
    protected void fillUpdateStatement(PreparedStatement statement, League league) throws SQLException{
        statement.setString(1, league.getName());
        statement.setString(2, league.getCountry());
        statement.setString(3, league.getSeason());
        statement.setInt(4, league.getId());
    }

    @Override
    protected void setGeneratedId(League entity, int id) {
        entity.setId(id);
    }

    @Override
    protected int getEntityId(League entity) {
       return entity.getId();
    }
}
