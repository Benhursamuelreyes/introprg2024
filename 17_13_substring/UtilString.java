public class UtilString {
    public static String normalitzarCaracter(String text) {
        String lletres =         "àèéíïòóúüçÀÈÉÍÏÒÓÚÇ";
        String lNornalitzades =  "aeeiioouucAEEIIOOUC";
        String resultat = "";
        for (int i = 0; i < text.length(); i++) {
            char lletra = text.charAt(i);
            for (int j = 0; j < lletres.length(); j++) {
                if (lletra == lletres.charAt(j) ){
                    lletra = lNornalitzades.charAt(j);
                    break;
                }
            }
            //afegir la lletra
            resultat += lletra;
        }
        return resultat;
    }
    public static boolean esSubstring(String text, String subtext, boolean estricte) {
        if (text.isEmpty()){
            return false;
        }
        if (subtext.length() > text.length()) {
            return false;
        }
        if (estricte == false) {
            text = normalitzarCaracter(text);
            text = text.toLowerCase();
            subtext = normalitzarCaracter(subtext);
            subtext = subtext.toLowerCase();
        }         
        return esSubstring(text, subtext);

    }
    public static boolean esSubstring(String text, String subtext) {
        if (text.isEmpty()){
            return false;
        }
    
        if (subtext.length() > text.length()) {
            return false;
        }
        for (int i = 0; i < text.length() - subtext.length() + 1; i++) {
            boolean esSubcadena = true;
            for (int j = 0; j < subtext.length(); j++) {
                if (subtext.charAt(j) != text.charAt(i + j)) {
                    esSubcadena = false;
                    break;
                }
            }
            if (esSubcadena) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println("text?");
        String text = Entrada.readLine();
        System.out.println(normalitzarCaracter(text));

    }
}