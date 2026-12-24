package pages;

import utils.DataBaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static pages.PgAmQueries.*;

public class PgAmPages {

    private String getStringValue(String query, String columnName) throws SQLException {
        try (Connection connection = DataBaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(query)) {
            if (rs.next()) {
                return rs.getString(columnName);
            }
        }
        return null;
    }

    public boolean hasAnyRecord() throws SQLException {
        try (Connection connection = DataBaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(
                     SELECT_LIMIT_ONE)) {
            return rs.next();
        }
    }

    public int getRowsCount() throws SQLException {
        try (Connection connection = DataBaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(
                     SELECT_COUNT)) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    public String getAmNameByOid(int oid) throws SQLException {
        return getStringValue(SELECT_BY_OID + oid, "amname");
    }

    public String getAmHandlerByOid(int oid) throws SQLException {
        return getStringValue(SELECT_BY_OID + oid, "amhandler");
    }

    public String getFirstAmNameDesc() throws SQLException {
        return getStringValue(SELECT_DESC, "amname");
    }
}

