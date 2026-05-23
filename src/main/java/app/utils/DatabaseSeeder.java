package app.utils;

import app.enums.MatchStatus;
import app.enums.UserRole;
import app.repository.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 * Creates tables and inserts demo data when the database is empty.
 * Supports both SQLite and MySQL.
 */
public final class DatabaseSeeder {
    private DatabaseSeeder() {}

    public static void initializeDatabase() {
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {

            if (DatabaseConnection.isSQLite(connection)) {
                statement.execute("PRAGMA foreign_keys = ON");
                createSQLiteTables(statement);
            } else {
                createMySQLTables(statement);
            }

            seedUsers(connection);
            seedFootballData(connection);
        } catch (Exception e) {
            throw new RuntimeException("Database initialization failed: " + e.getMessage(), e);
        }
    }

    private static void createSQLiteTables(Statement statement) throws Exception {
        statement.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "full_name TEXT NOT NULL," +
                "email TEXT NOT NULL UNIQUE," +
                "password_hash TEXT NOT NULL," +
                "role TEXT NOT NULL DEFAULT 'USER'," +
                "created_at TEXT DEFAULT CURRENT_TIMESTAMP" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS leagues (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "country TEXT NOT NULL," +
                "season TEXT NOT NULL," +
                "created_at TEXT DEFAULT CURRENT_TIMESTAMP" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS teams (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "league_id INTEGER NOT NULL," +
                "name TEXT NOT NULL," +
                "city TEXT NOT NULL," +
                "coach TEXT NOT NULL," +
                "founded_year INTEGER NOT NULL," +
                "FOREIGN KEY (league_id) REFERENCES leagues(id) ON DELETE CASCADE" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS players (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "team_id INTEGER NOT NULL," +
                "first_name TEXT NOT NULL," +
                "last_name TEXT NOT NULL," +
                "position TEXT NOT NULL," +
                "shirt_number INTEGER NOT NULL," +
                "nationality TEXT NOT NULL," +
                "age INTEGER NOT NULL," +
                "FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS matches (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "league_id INTEGER NOT NULL," +
                "home_team_id INTEGER NOT NULL," +
                "away_team_id INTEGER NOT NULL," +
                "match_date TEXT NOT NULL," +
                "home_score INTEGER NOT NULL DEFAULT 0," +
                "away_score INTEGER NOT NULL DEFAULT 0," +
                "status TEXT NOT NULL DEFAULT 'SCHEDULED'," +
                "stadium TEXT NOT NULL," +
                "FOREIGN KEY (league_id) REFERENCES leagues(id) ON DELETE CASCADE," +
                "FOREIGN KEY (home_team_id) REFERENCES teams(id) ON DELETE CASCADE," +
                "FOREIGN KEY (away_team_id) REFERENCES teams(id) ON DELETE CASCADE" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS standings (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "league_id INTEGER NOT NULL," +
                "team_id INTEGER NOT NULL," +
                "played INTEGER NOT NULL DEFAULT 0," +
                "wins INTEGER NOT NULL DEFAULT 0," +
                "draws INTEGER NOT NULL DEFAULT 0," +
                "losses INTEGER NOT NULL DEFAULT 0," +
                "goals_for INTEGER NOT NULL DEFAULT 0," +
                "goals_against INTEGER NOT NULL DEFAULT 0," +
                "goal_difference INTEGER NOT NULL DEFAULT 0," +
                "points INTEGER NOT NULL DEFAULT 0," +
                "UNIQUE (league_id, team_id)," +
                "FOREIGN KEY (league_id) REFERENCES leagues(id) ON DELETE CASCADE," +
                "FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE" +
                ")");
    }

    private static void createMySQLTables(Statement statement) throws Exception {
        statement.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "full_name VARCHAR(120) NOT NULL," +
                "email VARCHAR(120) NOT NULL UNIQUE," +
                "password_hash VARCHAR(255) NOT NULL," +
                "role VARCHAR(20) NOT NULL DEFAULT 'USER'," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS leagues (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(120) NOT NULL," +
                "country VARCHAR(120) NOT NULL," +
                "season VARCHAR(30) NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS teams (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "league_id INT NOT NULL," +
                "name VARCHAR(120) NOT NULL," +
                "city VARCHAR(120) NOT NULL," +
                "coach VARCHAR(120) NOT NULL," +
                "founded_year INT NOT NULL," +
                "CONSTRAINT fk_teams_leagues FOREIGN KEY (league_id) REFERENCES leagues(id) ON DELETE CASCADE" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS players (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "team_id INT NOT NULL," +
                "first_name VARCHAR(80) NOT NULL," +
                "last_name VARCHAR(80) NOT NULL," +
                "position VARCHAR(50) NOT NULL," +
                "shirt_number INT NOT NULL," +
                "nationality VARCHAR(80) NOT NULL," +
                "age INT NOT NULL," +
                "CONSTRAINT fk_players_teams FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS matches (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "league_id INT NOT NULL," +
                "home_team_id INT NOT NULL," +
                "away_team_id INT NOT NULL," +
                "match_date DATETIME NOT NULL," +
                "home_score INT NOT NULL DEFAULT 0," +
                "away_score INT NOT NULL DEFAULT 0," +
                "status VARCHAR(30) NOT NULL DEFAULT 'SCHEDULED'," +
                "stadium VARCHAR(120) NOT NULL," +
                "CONSTRAINT fk_matches_leagues FOREIGN KEY (league_id) REFERENCES leagues(id) ON DELETE CASCADE," +
                "CONSTRAINT fk_matches_home_team FOREIGN KEY (home_team_id) REFERENCES teams(id) ON DELETE CASCADE," +
                "CONSTRAINT fk_matches_away_team FOREIGN KEY (away_team_id) REFERENCES teams(id) ON DELETE CASCADE" +
                ")");

        statement.executeUpdate("CREATE TABLE IF NOT EXISTS standings (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "league_id INT NOT NULL," +
                "team_id INT NOT NULL," +
                "played INT NOT NULL DEFAULT 0," +
                "wins INT NOT NULL DEFAULT 0," +
                "draws INT NOT NULL DEFAULT 0," +
                "losses INT NOT NULL DEFAULT 0," +
                "goals_for INT NOT NULL DEFAULT 0," +
                "goals_against INT NOT NULL DEFAULT 0," +
                "goal_difference INT NOT NULL DEFAULT 0," +
                "points INT NOT NULL DEFAULT 0," +
                "UNIQUE KEY uq_standings_league_team (league_id, team_id)," +
                "CONSTRAINT fk_standings_leagues FOREIGN KEY (league_id) REFERENCES leagues(id) ON DELETE CASCADE," +
                "CONSTRAINT fk_standings_teams FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE" +
                ")");
    }

    private static void seedUsers(Connection connection) throws Exception {
        if (count(connection, "users") > 0) return;
        try (PreparedStatement ps = connection.prepareStatement("INSERT INTO users(full_name, email, password_hash, role) VALUES (?, ?, ?, ?)")) {
            ps.setString(1, "System Administrator");
            ps.setString(2, "admin@football.com");
            ps.setString(3, PasswordHasher.hash("admin123"));
            ps.setString(4, UserRole.ADMIN.name());
            ps.executeUpdate();

            ps.setString(1, "Normal User");
            ps.setString(2, "user@football.com");
            ps.setString(3, PasswordHasher.hash("user123"));
            ps.setString(4, UserRole.USER.name());
            ps.executeUpdate();
        }
    }

    private static void seedFootballData(Connection connection) throws Exception {
        if (count(connection, "leagues") > 0) return;

        int superLiga = insertLeague(connection, "Kosovo Superliga", "Kosovo", "2025/2026");
        int premier = insertLeague(connection, "Premier League", "England", "2025/2026");

        int ballkani = insertTeam(connection, superLiga, "FC Ballkani", "Suhareka", "Ilir Daja", 1947);
        int drita = insertTeam(connection, superLiga, "FC Drita", "Gjilan", "Zekirija Ramadani", 1947);
        int prishtina = insertTeam(connection, superLiga, "FC Prishtina", "Prishtina", "Mirel Josa", 1922);
        int llapi = insertTeam(connection, superLiga, "KF Llapi", "Podujeva", "Tahir Batatina", 1932);

        int arsenal = insertTeam(connection, premier, "Arsenal", "London", "Mikel Arteta", 1886);
        int city = insertTeam(connection, premier, "Manchester City", "Manchester", "Pep Guardiola", 1880);
        int liverpool = insertTeam(connection, premier, "Liverpool", "Liverpool", "Arne Slot", 1892);
        int chelsea = insertTeam(connection, premier, "Chelsea", "London", "Enzo Maresca", 1905);

        insertPlayers(connection, ballkani, "Ballkani");
        insertPlayers(connection, drita, "Drita");
        insertPlayers(connection, prishtina, "Prishtina");
        insertPlayers(connection, llapi, "Llapi");
        insertPlayers(connection, arsenal, "Arsenal");
        insertPlayers(connection, city, "City");
        insertPlayers(connection, liverpool, "Liverpool");
        insertPlayers(connection, chelsea, "Chelsea");

        insertMatch(connection, superLiga, ballkani, drita, LocalDateTime.now().minusDays(95), 2, 1, MatchStatus.FINISHED, "Stadiumi i Qytetit");
        insertMatch(connection, superLiga, prishtina, llapi, LocalDateTime.now().minusDays(82), 1, 1, MatchStatus.FINISHED, "Fadil Vokrri");
        insertMatch(connection, superLiga, drita, prishtina, LocalDateTime.now().minusDays(61), 3, 0, MatchStatus.FINISHED, "Gjilan Stadium");
        insertMatch(connection, superLiga, llapi, ballkani, LocalDateTime.now().minusDays(43), 1, 2, MatchStatus.FINISHED, "Zahir Pajaziti");
        insertMatch(connection, superLiga, ballkani, prishtina, LocalDateTime.now().minusDays(18), 4, 2, MatchStatus.FINISHED, "Stadiumi i Qytetit");
        insertMatch(connection, superLiga, drita, llapi, LocalDateTime.now().minusDays(9), 2, 2, MatchStatus.FINISHED, "Gjilan Stadium");
        insertMatch(connection, superLiga, llapi, ballkani, LocalDateTime.now().plusDays(3), 0, 0, MatchStatus.SCHEDULED, "Zahir Pajaziti");
        insertMatch(connection, superLiga, prishtina, drita, LocalDateTime.now().plusDays(10), 0, 0, MatchStatus.SCHEDULED, "Fadil Vokrri");

        insertMatch(connection, premier, arsenal, city, LocalDateTime.now().minusDays(88), 1, 2, MatchStatus.FINISHED, "Emirates Stadium");
        insertMatch(connection, premier, liverpool, chelsea, LocalDateTime.now().minusDays(75), 2, 2, MatchStatus.FINISHED, "Anfield");
        insertMatch(connection, premier, city, chelsea, LocalDateTime.now().minusDays(52), 3, 1, MatchStatus.FINISHED, "Etihad Stadium");
        insertMatch(connection, premier, arsenal, liverpool, LocalDateTime.now().minusDays(29), 2, 0, MatchStatus.FINISHED, "Emirates Stadium");
        insertMatch(connection, premier, chelsea, arsenal, LocalDateTime.now().minusDays(14), 1, 1, MatchStatus.FINISHED, "Stamford Bridge");
        insertMatch(connection, premier, city, liverpool, LocalDateTime.now().plusDays(5), 0, 0, MatchStatus.SCHEDULED, "Etihad Stadium");
        insertMatch(connection, premier, chelsea, city, LocalDateTime.now().plusDays(12), 0, 0, MatchStatus.SCHEDULED, "Stamford Bridge");
    }

    private static long count(Connection connection, String table) throws Exception {
        try (ResultSet rs = connection.createStatement().executeQuery("SELECT COUNT(*) FROM " + table)) {
            rs.next();
            return rs.getLong(1);
        }
    }

    private static int insertLeague(Connection c, String name, String country, String season) throws Exception {
        try (PreparedStatement ps = c.prepareStatement("INSERT INTO leagues(name,country,season) VALUES (?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, country);
            ps.setString(3, season);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                keys.next();
                return keys.getInt(1);
            }
        }
    }

    private static int insertTeam(Connection c, int leagueId, String name, String city, String coach, int foundedYear) throws Exception {
        try (PreparedStatement ps = c.prepareStatement("INSERT INTO teams(league_id,name,city,coach,founded_year) VALUES (?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, leagueId);
            ps.setString(2, name);
            ps.setString(3, city);
            ps.setString(4, coach);
            ps.setInt(5, foundedYear);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                keys.next();
                return keys.getInt(1);
            }
        }
    }

    private static void insertPlayers(Connection c, int teamId, String prefix) throws Exception {
        String[][] data = {
                {"Goalkeeper", "1"}, {"Defender", "4"}, {"Midfielder", "8"}, {"Forward", "9"}
        };
        try (PreparedStatement ps = c.prepareStatement("INSERT INTO players(team_id,first_name,last_name,position,shirt_number,nationality,age) VALUES (?,?,?,?,?,?,?)")) {
            for (int i = 0; i < data.length; i++) {
                ps.setInt(1, teamId);
                ps.setString(2, prefix);
                ps.setString(3, "Player " + (i + 1));
                ps.setString(4, data[i][0]);
                ps.setInt(5, Integer.parseInt(data[i][1]));
                ps.setString(6, "Kosovo");
                ps.setInt(7, 20 + i);
                ps.executeUpdate();
            }
        }
    }

    private static void insertMatch(Connection c, int leagueId, int homeTeamId, int awayTeamId, LocalDateTime date,
                                    int homeScore, int awayScore, MatchStatus status, String stadium) throws Exception {
        try (PreparedStatement ps = c.prepareStatement("INSERT INTO matches(league_id,home_team_id,away_team_id,match_date,home_score,away_score,status,stadium) VALUES (?,?,?,?,?,?,?,?)")) {
            ps.setInt(1, leagueId);
            ps.setInt(2, homeTeamId);
            ps.setInt(3, awayTeamId);
            ps.setTimestamp(4, Timestamp.valueOf(date));
            ps.setInt(5, homeScore);
            ps.setInt(6, awayScore);
            ps.setString(7, status.name());
            ps.setString(8, stadium);
            ps.executeUpdate();
        }
    }
}
