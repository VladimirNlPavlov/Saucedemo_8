package pages;

public class PgAmQueries {
    public static final String SELECT_LIMIT_ONE = "SELECT * FROM pg_catalog.pg_am LIMIT 1";
    public static final String SELECT_COUNT = "SELECT COUNT(*) AS total FROM pg_catalog.pg_am";
    public static final String SELECT_BY_OID = "SELECT * FROM pg_catalog.pg_am WHERE oid = ";
    public static final String SELECT_DESC = "SELECT * FROM pg_catalog.pg_am ORDER BY amname DESC LIMIT 1";
}
