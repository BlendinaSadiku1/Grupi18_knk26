package app.repository;

import app.enums.UserRole;
import app.exceptions.DatabaseException;
import app.mappers.RowMapper;
import app.mappers.UserMapper;
import app.models.User;
import app.utils.PasswordHasher;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.*;
import java.util.Optional;

public class UserRepository extends BaseRepository<User> {
    private final UserMapper mapper = new UserMapper();

    @Override protected String tableName() { return "users"; }
    @Override protected RowMapper<User> mapper() { return mapper; }

    @Override
    protected String getInsertQuery() {
        return "INSERT INTO users(full_name, email, password_hash, role) VALUES (?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateQuery() {
        return "UPDATE users SET full_name = ?, email = ?, password_hash = ?, role = ? WHERE id = ?";
    }

    @Override
    protected void fillCreateStatement(PreparedStatement statement, User user) throws SQLException {
        statement.setString(1, user.getFullName());
        statement.setString(2, user.getEmail());
        statement.setString(3, user.getPasswordHash());
        statement.setString(4, user.getRole().name());
    }

    @Override
    protected void fillUpdateStatement(PreparedStatement statement, User user) throws SQLException {
        statement.setString(1, user.getFullName());
        statement.setString(2, user.getEmail());
        statement.setString(3, user.getPasswordHash());
        statement.setString(4, user.getRole().name());
        statement.setInt(5, user.getId());
    }

    @Override protected void setGeneratedId(User entity, int id) { entity.setId(id); }
    @Override protected int getEntityId(User entity) { return entity.getId(); }

    public Optional<User> findByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) return Optional.of(mapper.map(resultSet));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not find user by email", e);
        }
    }
    public Optional<User> findByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) return Optional.of(mapper.map(resultSet));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not find user by email", e);
        }
    }

    public boolean updateRole(int userId, UserRole role) {
        String sql = "UPDATE users SET role = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, role.name());
            statement.setInt(2, userId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseException("Could not update user role", e);
        }
    }
    public boolean updatePasswordByEmail(String email, String newPassword) {
        String sql = "UPDATE users SET password_hash = ? WHERE email = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            String hashedPassword = PasswordHasher.hash(newPassword);

            ps.setString(1, hashedPassword);
            ps.setString(2, email);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Password reset failed", e);
        }
    }
}
