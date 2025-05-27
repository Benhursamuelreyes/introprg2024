import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Zoo {
    private static final String NOM_BASE_DE_DADES = "animals.bd";
    private static final String CADENA_DE_CONNEXIO = "jdbc:sqlite:" + NOM_BASE_DE_DADES;
    private Connection conn = null;

    // Mètodes existents (connecta, desconnecta, creaTaulaCategories, eliminaTaulaCategories)
    // ... (mantenir els mètodes anteriors tal com estaven)

    public void afegeixCategoria(Categoria categoria) throws SQLException {
        String sql = "INSERT INTO CATEGORIES (nom) VALUES (?)";
        try (PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, categoria.getNom());
            pst.executeUpdate();
            
            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) {
                    categoria = new Categoria(rs.getInt(1), categoria.getNom());
                }
            }
        }
    }

    public List<Categoria> recuperaCategories() throws SQLException {
        List<Categoria> categories = new ArrayList<>();
        String sql = "SELECT id, nom FROM CATEGORIES ORDER BY id";
        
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