package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.PgAmPages;

import java.sql.SQLException;

public class DataBaseTest {
    private final PgAmPages pgAmPages = new PgAmPages();

    @Test
    public void testConnection() throws SQLException {
            Assertions.assertTrue(pgAmPages.hasAnyRecord());
    }

    @Test
    public void testRowsCount() throws SQLException {
        Assertions.assertEquals(7, pgAmPages.getRowsCount());
    }

    @Test
    public void testFindById() throws SQLException {
        Assertions.assertEquals("btree", pgAmPages.getAmNameByOid(403));
        Assertions.assertEquals("bthandler", pgAmPages.getAmHandlerByOid(403));
    }

    @Test
    public void testSelectNotFound() throws SQLException {
        Assertions.assertNull(pgAmPages.getAmNameByOid(999));
    }

    @Test
    public void testSortByAmnameDsc() throws SQLException {
        Assertions.assertEquals("spgist", pgAmPages.getFirstAmNameDesc());

    }
}
