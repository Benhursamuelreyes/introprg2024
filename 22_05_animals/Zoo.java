import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Zoo {
    private static final String NOM_BASE_DE_DADES = "animals.bd";
    private static final String CADENA_DE_CONNEXIO = "jdbc:sqlite:" + NOM_BASE_DE_DADES;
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
        // Primer eliminem ANIMALS per mantenir integritat referencial
        eliminaTaulaAnimals();
        
        String sql = "DROP TABLE IF EXISTS CATEGORIES";
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    public void creaTaulaCategories() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS CATEGORIES (" +
                   "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                   "nom VARCHAR(40))";
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    public void eliminaTaulaAnimals() throws SQLException {
        String sql = "DROP TABLE IF EXISTS ANIMALS";
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    public void creaTaulaAnimals() throws SQLException {
        // Primer ens assegurem que existeix CATEGORIES
        creaTaulaCategories();
        
        String sql = "CREATE TABLE IF NOT EXISTS ANIMALS (" +
                   "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                   "nom VARCHAR(40)," +
                   "categoria_id INTEGER," +
                   "FOREIGN KEY (categoria_id) REFERENCES CATEGORIES(id))";
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    public String getNomTaules() throws SQLException {
        String sql = "SELECT name FROM sqlite_schema " +
                   "WHERE name NOT LIKE 'sqlite%' " +
                   "ORDER BY name";
        List<String> taules = new ArrayList<>();
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) { 
                taules.add(rs.getString("name")); 
            }
            rs.close();
        }
        return taules.size() > 0 ? String.join(", ", taules) : "cap";
    }

    public void afegeixCategoria(Categoria categoria) throws SQLException {
        String sql = String.format(
            "INSERT INTO CATEGORIES (nom) VALUES ('%s')",
            categoria.getNom());
    Statement st = null;
    try {
        st = conn.createStatement();
        st.executeUpdate(sql);
        
        // Obtenim la categoria inserida amb el seu ID
        Categoria categoriaInserida = obteCategoriaPerNom(categoria.getNom());
        if (categoriaInserida != null) {
            categoria.setId(categoriaInserida.getId());
        }
    } finally {
        if (st != null) {
            st.close();
        }
    }
    }

    public List<Categoria> recuperaCategories() throws SQLException {
        List<Categoria> categories = new ArrayList<>();
        // Canviem l'ordenació a DESC per obtenir l'ordre esperat
        String sql = "SELECT id, nom FROM CATEGORIES ORDER BY id DESC";
        
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                categories.add(new Categoria(rs.getInt("id"), rs.getString("nom")));
            }
        }
        return categories;
    }

    public Categoria obteCategoriaPerNom(String nom) throws SQLException {
        String sql = "SELECT id, nom FROM CATEGORIES WHERE nom = ? ORDER BY id LIMIT 1";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, nom);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Categoria(rs.getInt("id"), rs.getString("nom"));
                }
            }
        }
        return null;
    }
}