import java.util.List;

public class ZooUtils {
    public static void mostraCategories(List<Categoria> categories) {
        if (categories == null || categories.isEmpty()) {
            System.out.println("Cap categoria");
            return;
        }
        
        System.out.println("Nombre de categories: " + categories.size());
        for (Categoria categoria : categories) {
            System.out.println("\t" + categoria);
        }
    }
}