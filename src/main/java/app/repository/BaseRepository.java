package app.repository;

import app.exceptions.DatabaseException;
import app.mappers.RowMapper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class BaseRepository<T> implements IRepository<T> {

    protected abstract String tableName();
    protected abstract RowMapper<T> mapper();
    protected abstract String getInsertQuery();
    protected abstract String getUpdateQuery();
    protected abstract void fillCreateStatement(PreparedStatement statement, T entity) throws SQLException;
    protected abstract void fillUpdateStatement(PreparedStatement statement, T entity) throws SQLException;
    protected abstract void setGeneratedId(T entity, int id);
    protected abstract int getEntityId(T entity);

    @Override
    public List<T> findAll() {
        String sql = "SELECT * FROM " + tableName() + " ORDER BY id DESC";
        List<T> items = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                items.add(mapper().map(resultSet));
            }
            return items;
        } catch (SQLException e) {
            throw new DatabaseException("Could not load records from " + tableName(), e);
        }
    }

    @Override
    public Optional<T> findById(int id) {
        String sql = "SELECT * FROM " + tableName() + " WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapper().map(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not find record by id in " + tableName(), e);
        }
    }

    @Override
    public T create(T entity) {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(getInsertQuery(), Statement.RETURN_GENERATED_KEYS)) {
            fillCreateStatement(statement, entity);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    setGeneratedId(entity, keys.getInt(1));
                }
            }
            return entity;
        } catch (SQLException e) {
            throw new DatabaseException("Could not create record in " + tableName(), e);
        }
    }

    @Override
    public boolean update(T entity) {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(getUpdateQuery())) {
            fillUpdateStatement(statement, entity);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Could not update record in " + tableName(), e);
        }
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM " + tableName() + " WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Could not delete record from " + tableName(), e);
        }
    }

    @Override
    public long count() {
        String sql = "SELECT COUNT(*) FROM " + tableName();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            return resultSet.getLong(1);
        } catch (SQLException e) {
            throw new DatabaseException("Could not count records from " + tableName(), e);
        }
    }
}
