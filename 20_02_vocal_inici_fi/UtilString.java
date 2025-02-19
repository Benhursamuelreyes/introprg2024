/*
 * public static boolean esVocal(char c) {
        String vocales = "aeiouàèéíïòóúü";
        c = Character.toLowerCase(c);
        for (int i = 0; i < vocales.length(); i++) {
            if (c == vocales.charAt(i)) {
                return true;
            }
        }        
        return false;
    }
 */

public class UtilString {
    public static boolean esVocal(char c) {
        String vocales = "aeiouàèéíïòóúü";
        c = Character.toLowerCase(c);
        for (int i = 0; i < vocales.length(); i++) {
            if (c == vocales.charAt(i)) {
                return true;
            }
        }        
        return false;
    }
}
