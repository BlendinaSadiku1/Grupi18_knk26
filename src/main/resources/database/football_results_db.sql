CREATE DATABASE football_results_db;

USE football_results_db;

-- USERS
CREATE TABLE users (
    id INTEGER PRIMARY KEY auto_increment,
    full_name TEXT NOT NULL,
    username TEXT NOT NULL UNIQUE,
    email TEXT UNIQUE,
    password_hash TEXT NOT NULL,
    created_at TEXT DEFAULT CURRENT_TIMESTAMP
);

-- LEAGUES
CREATE TABLE leagues (
    id INTEGER PRIMARY KEY auto_increment,
    name TEXT NOT NULL UNIQUE,
    country TEXT NOT NULL,
    season TEXT NOT NULL,
    created_at TEXT DEFAULT CURRENT_TIMESTAMP
);

-- TEAMS
CREATE TABLE teams (
    id INTEGER PRIMARY KEY auto_increment,
    name TEXT NOT NULL,
    country TEXT NOT NULL,
    city TEXT,
    stadium TEXT,
    founded_year INTEGER,
    league_id INTEGER NOT NULL,
    is_active INTEGER DEFAULT 1,

    FOREIGN KEY (league_id) REFERENCES leagues(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- PLAYERS
CREATE TABLE players (
    id INTEGER PRIMARY KEY auto_increment,
    first_name TEXT NOT NULL,
    last_name TEXT NOT NULL,
    age INTEGER,
    position TEXT NOT NULL,
    shirt_number INTEGER,
    preferred_foot TEXT,
    is_captain INTEGER DEFAULT 0,
    team_id INTEGER NOT NULL,

    FOREIGN KEY (team_id) REFERENCES teams(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- MATCHES
CREATE TABLE matches (
    id INTEGER PRIMARY KEY auto_increment,
    league_id INTEGER NOT NULL,
    home_team_id INTEGER NOT NULL,
    away_team_id INTEGER NOT NULL,
    home_score INTEGER DEFAULT 0,
    away_score INTEGER DEFAULT 0,
    match_date TEXT NOT NULL,
    stadium TEXT,
    status TEXT NOT NULL DEFAULT 'SCHEDULED',

    FOREIGN KEY (league_id) REFERENCES leagues(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    FOREIGN KEY (home_team_id) REFERENCES teams(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    FOREIGN KEY (away_team_id) REFERENCES teams(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CHECK (home_team_id <> away_team_id),
    CHECK (status IN ('SCHEDULED', 'LIVE', 'FINISHED')),
    CHECK (home_score >= 0),
    CHECK (away_score >= 0)
);


CREATE TABLE standings (
    id INTEGER PRIMARY KEY auto_increment,
    league_id INTEGER NOT NULL,
    team_id INTEGER NOT NULL,
    played INTEGER DEFAULT 0,
    wins INTEGER DEFAULT 0,
    draws INTEGER DEFAULT 0,
    losses INTEGER DEFAULT 0,
    goals_for INTEGER DEFAULT 0,
    goals_against INTEGER DEFAULT 0,
    goal_difference INTEGER DEFAULT 0,
    points INTEGER DEFAULT 0,

    FOREIGN KEY (league_id) REFERENCES leagues(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    FOREIGN KEY (team_id) REFERENCES teams(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    UNIQUE (league_id, team_id)
);


CREATE TABLE predictions (
    id INTEGER PRIMARY KEY auto_increment,
    match_id INTEGER NOT NULL,
    predicted_winner_team_id INTEGER,
    confidence_percentage REAL,
    reason TEXT,
    created_at TEXT DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (match_id) REFERENCES matches(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    FOREIGN KEY (predicted_winner_team_id) REFERENCES teams(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);



-- LEAGUES
INSERT INTO leagues (id, name, country, season)
VALUES
(1, 'Premier League', 'England', '2025/2026'),
(2, 'La Liga', 'Spain', '2025/2026'),
(3, 'Serie A', 'Italy', '2025/2026'),
(4, 'Bundesliga', 'Germany', '2025/2026'),
(5, 'Ligue 1', 'France', '2025/2026'),
(6, 'Superliga e Kosovës', 'Kosovo', '2025/2026'),
(7, 'Champions League', 'Europe', '2025/2026'),
(8, 'Europa League', 'Europe', '2025/2026'),
(9, 'Eredivisie', 'Netherlands', '2025/2026'),
(10, 'Primeira Liga', 'Portugal', '2025/2026');

-- TEAMS
INSERT INTO teams (id, name, country, city, stadium, founded_year, league_id, is_active)
VALUES
(1, 'Liverpool', 'England', 'Liverpool', 'Anfield', 1892, 1, 1),
(2, 'Manchester City', 'England', 'Manchester', 'Etihad Stadium', 1880, 1, 1),
(3, 'Barcelona', 'Spain', 'Barcelona', 'Camp Nou', 1899, 2, 1),
(4, 'Real Madrid', 'Spain', 'Madrid', 'Santiago Bernabeu', 1902, 2, 1),
(5, 'Inter', 'Italy', 'Milan', 'San Siro', 1908, 3, 1),
(6, 'Juventus', 'Italy', 'Turin', 'Allianz Stadium', 1897, 3, 1),
(7, 'Bayern Munich', 'Germany', 'Munich', 'Allianz Arena', 1900, 4, 1),
(8, 'Borussia Dortmund', 'Germany', 'Dortmund', 'Signal Iduna Park', 1909, 4, 1),
(9, 'Paris Saint-Germain', 'France', 'Paris', 'Parc des Princes', 1970, 5, 1),
(10, 'Marseille', 'France', 'Marseille', 'Orange Velodrome', 1899, 5, 1),
(11, 'Prishtina', 'Kosovo', 'Prishtina', 'Fadil Vokrri Stadium', 1922, 6, 1),
(12, 'Drita', 'Kosovo', 'Gjilan', 'Gjilan City Stadium', 1947, 6, 1),
(13, 'Ajax', 'Netherlands', 'Amsterdam', 'Johan Cruyff Arena', 1900, 9, 1),
(14, 'Benfica', 'Portugal', 'Lisbon', 'Estadio da Luz', 1904, 10, 1),
(15, 'Arsenal', 'England', 'London', 'Emirates Stadium', 1886, 1, 1);

-- PLAYERS
INSERT INTO players (id, first_name, last_name, age, position, shirt_number, preferred_foot, is_captain, team_id)
VALUES
(1, 'Mohamed', 'Salah', 33, 'Forward', 11, 'Left', 1, 1),
(2, 'Erling', 'Haaland', 25, 'Forward', 9, 'Left', 0, 2),
(3, 'Pedri', 'Gonzalez', 23, 'Midfielder', 8, 'Right', 0, 3),
(4, 'Jude', 'Bellingham', 22, 'Midfielder', 5, 'Right', 0, 4),
(5, 'Lautaro', 'Martinez', 28, 'Forward', 10, 'Right', 1, 5),
(6, 'Dusan', 'Vlahovic', 25, 'Forward', 9, 'Left', 0, 6),
(7, 'Joshua', 'Kimmich', 30, 'Midfielder', 6, 'Right', 1, 7),
(8, 'Marco', 'Reus', 36, 'Midfielder', 11, 'Right', 1, 8),
(9, 'Kylian', 'Mbappe', 26, 'Forward', 7, 'Right', 1, 9),
(10, 'Pierre', 'Aubameyang', 36, 'Forward', 10, 'Right', 0, 10),
(11, 'Leotrim', 'Kryeziu', 26, 'Forward', 9, 'Right', 0, 11),
(12, 'Blerim', 'Krasniqi', 29, 'Midfielder', 8, 'Right', 1, 12),
(13, 'Steven', 'Bergwijn', 28, 'Forward', 7, 'Right', 1, 13),
(14, 'Angel', 'Di Maria', 37, 'Winger', 11, 'Left', 0, 14),
(15, 'Bukayo', 'Saka', 24, 'Winger', 7, 'Left', 0, 15);

-- MATCHES
INSERT INTO matches (id, league_id, home_team_id, away_team_id, home_score, away_score, match_date, stadium, status)
VALUES
(1, 1, 1, 2, 2, 1, '2025-09-12', 'Anfield', 'FINISHED'),
(2, 2, 3, 4, 1, 1, '2025-09-14', 'Camp Nou', 'FINISHED'),
(3, 3, 5, 6, 3, 2, '2025-09-16', 'San Siro', 'FINISHED'),
(4, 4, 7, 8, 4, 1, '2025-09-18', 'Allianz Arena', 'FINISHED'),
(5, 5, 9, 10, 2, 0, '2025-09-20', 'Parc des Princes', 'FINISHED'),
(6, 6, 11, 12, 1, 2, '2025-09-22', 'Fadil Vokrri Stadium', 'FINISHED'),
(7, 9, 13, 14, 0, 0, '2025-09-24', 'Johan Cruyff Arena', 'FINISHED'),
(8, 1, 15, 1, 2, 2, '2025-09-26', 'Emirates Stadium', 'FINISHED'),
(9, 1, 2, 15, 0, 0, '2025-10-01', 'Etihad Stadium', 'SCHEDULED'),
(10, 2, 4, 3, 0, 0, '2025-10-03', 'Santiago Bernabeu', 'SCHEDULED'),
(11, 3, 6, 5, 0, 0, '2025-10-05', 'Allianz Stadium', 'SCHEDULED'),
(12, 4, 8, 7, 0, 0, '2025-10-07', 'Signal Iduna Park', 'SCHEDULED'),
(13, 5, 10, 9, 0, 0, '2025-10-09', 'Orange Velodrome', 'SCHEDULED'),
(14, 6, 12, 11, 0, 0, '2025-10-11', 'Gjilan City Stadium', 'SCHEDULED'),
(15, 7, 1, 4, 1, 0, '2025-10-13', 'Anfield', 'LIVE');

-- STANDINGS
INSERT INTO standings (id, league_id, team_id, played, wins, draws, losses, goals_for, goals_against, goal_difference, points)
VALUES
(1, 1, 1, 2, 1, 1, 0, 4, 3, 1, 4),
(2, 1, 2, 2, 0, 1, 1, 1, 2, -1, 1),
(3, 1, 15, 2, 0, 2, 0, 2, 2, 0, 2),
(4, 2, 3, 1, 0, 1, 0, 1, 1, 0, 1),
(5, 2, 4, 1, 0, 1, 0, 1, 1, 0, 1),
(6, 3, 5, 1, 1, 0, 0, 3, 2, 1, 3),
(7, 3, 6, 1, 0, 0, 1, 2, 3, -1, 0),
(8, 4, 7, 1, 1, 0, 0, 4, 1, 3, 3),
(9, 4, 8, 1, 0, 0, 1, 1, 4, -3, 0),
(10, 5, 9, 1, 1, 0, 0, 2, 0, 2, 3),
(11, 5, 10, 1, 0, 0, 1, 0, 2, -2, 0),
(12, 6, 11, 1, 0, 0, 1, 1, 2, -1, 0),
(13, 6, 12, 1, 1, 0, 0, 2, 1, 1, 3),
(14, 9, 13, 1, 0, 1, 0, 0, 0, 0, 1),
(15, 10, 14, 1, 0, 1, 0, 0, 0, 0, 1);

-- PREDICTIONS
INSERT INTO predictions (id, match_id, predicted_winner_team_id, confidence_percentage, reason)
VALUES
(1, 9, 2, 58.5, 'Manchester City has strong attacking performance and home advantage.'),
(2, 10, 4, 61.0, 'Real Madrid has better recent form and plays at home.'),
(3, 11, 5, 55.0, 'Inter won the previous match and has higher goal difference.'),
(4, 12, 7, 64.5, 'Bayern Munich has stronger statistics in goals scored.'),
(5, 13, 9, 67.0, 'PSG has higher attacking quality and better standings.'),
(6, 14, 12, 52.0, 'Drita won the previous match against Prishtina.'),
(7, 15, 1, 57.0, 'Liverpool is currently leading and has home advantage.'),
(8, 1, 1, 60.0, 'Liverpool had better finishing and won the match.'),
(9, 2, NULL, 50.0, 'Both teams showed balanced performance.'),
(10, 3, 5, 59.0, 'Inter scored more goals and controlled the match.'),
(11, 4, 7, 70.0, 'Bayern Munich had dominant result and higher goal difference.'),
(12, 5, 9, 66.0, 'PSG kept a clean sheet and won comfortably.'),
(13, 6, 12, 54.0, 'Drita had better efficiency in attack.'),
(14, 7, NULL, 50.0, 'The match ended in a draw with equal performance.'),
(15, 8, NULL, 50.0, 'Arsenal and Liverpool ended with equal score.');

