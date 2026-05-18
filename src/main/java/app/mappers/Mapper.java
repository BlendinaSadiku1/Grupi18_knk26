package app.mappers;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface Mapper<T> {
    T getFromResultSet(ResultSet rs) throws SQLException;
}
