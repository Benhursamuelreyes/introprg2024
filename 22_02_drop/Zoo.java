import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Zoo {
    private static final String NOM_BASE_DE_DADES = "animals.bd";
    private static final String CADENA_DE_CONNEXIO = "jdbc:sqlite:" +
                                                   NOM_BASE_DE_DADES;
    private Connection conn = null;

    public void connecta() throws SQLException {
        if (conn != null) return;
        conn = DriverManager.getConnection(CADENA_DE_CONNEXIO);
    }

    public void desconnecta() throws SQLException {
        if (conn == null) return;
        conn.close();
        conn = null;
    }

    public void eliminaTaulaCategories() throws SQLException {
        String sql = "DROP TABLE IF EXISTS CATEGORIES";
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    public void creaTaulaCategories() throws SQLException {
        // Primer eliminem la taula si existeix (per assegurar-nos de crear-la de zero)
        eliminaTaulaCategories();
        
        // Després la creem
        String sql = "CREATE TABLE CATEGORIES (" +
                   "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                   "nom VARCHAR(40) NOT NULL UNIQUE)";
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }
    
    public boolean existeixTaulaCategories() throws SQLException {
        String sql = "SELECT name FROM sqlite_master WHERE type='table' AND name='CATEGORIES'";
        try (Statement st = conn.createStatement();
             var rs = st.executeQuery(sql)) {
            return rs.next();
        }
    }
}