package app.mappers;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

final class MapperUtil {
    private MapperUtil() {}

    static boolean hasColumn(ResultSet rs, String columnName) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        for (int i = 1; i <= metaData.getColumnCount(); i++) {
            if (columnName.equalsIgnoreCase(metaData.getColumnLabel(i))) {
                return true;
            }
        }
        return false;
    }

    static LocalDateTime toLocalDateTime(Timestamp timestamp) {
        return timestamp == null ? null : timestamp.toLocalDateTime();
    }
    /**
     * SQLite stores dates differently than MySQL.
     * This helper safely supports:
     *
     * - MySQL TIMESTAMP
     * - SQLite ISO text
     * - SQLite milliseconds timestamp
     */
    static LocalDateTime getLocalDateTime(ResultSet rs, String columnName) throws SQLException {

        try {
            Timestamp timestamp = rs.getTimestamp(columnName);

            if (timestamp != null) {
                return timestamp.toLocalDateTime();
            }

        } catch (Exception ignored) {
        }

        String value = rs.getString(columnName);

        if (value == null || value.isBlank()) {
            return null;
        }

        value = value.trim();

        try {

            // Handles milliseconds timestamp:
            // example: 1779795067914
            if (value.matches("\\d+")) {
                long millis = Long.parseLong(value);

                return new Timestamp(millis).toLocalDateTime();
            }

            // SQLite text dates
            value = value.replace(' ', 'T');

            // Remove milliseconds if present
            if (value.length() > 19) {
                value = value.substring(0, 19);
            }

            return LocalDateTime.parse(value);

        } catch (Exception e) {

            System.out.println("Date parse error for value: " + value);

            return null;
        }
    }

}
