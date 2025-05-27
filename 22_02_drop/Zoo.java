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
        eliminaTaulaCategories(); // Assegurem que la taula no existeix
        String sql = "CREATE TABLE CATEGORIES (" +
                   "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                   "nom VARCHAR(40))";  // Fix: Parèntesi tancat afegit
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }
}