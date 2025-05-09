import java.util.Objects;

public class Adressa implements Comparable<Adressa> {
    private String identificador;
    private String domini;

    private Adressa(String identificador, String domini) {
        this.identificador = identificador;
        this.domini = domini;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getDomini() {
        return domini;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public void setDomini(String domini) {
        if (domini != null && domini.contains(".") && !domini.startsWith(".") 
            && !domini.endsWith(".") && !domini.contains("..")) {
            this.domini = domini;
        } else {
            throw new IllegalArgumentException("Domini no vàlid");
        }
    }

    public static Adressa fromString(String text) {
        if (!esValida(text)) {
            throw new IllegalArgumentException("Adreça no vàlida");
        }
        String[] parts = text.split("@");
        return new Adressa(parts[0], parts[1]);
    }
    public static boolean esValida(String text) {
        if (text == null || text.isEmpty()) return false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!(Character.isLetterOrDigit(c) || c == '-' || c == '_' || c == '.' || c == '@' || c == '+')) {
                return false;
            }
        }
        int atIndex = text.indexOf('@');
        if (atIndex == -1 || atIndex != text.lastIndexOf('@')) {
            return false;
        }
        if (atIndex < 1) {
            return false;
        }
        String domini = text.substring(atIndex + 1);
        if (domini.indexOf('.') == -1) {
            return false;
        }
        if (domini.startsWith(".") || domini.endsWith(".") || domini.contains("..")) {
            return false;
        }
        int lastDot = domini.lastIndexOf('.');
        String tld = domini.substring(lastDot + 1);
        if (tld.length() < 2) {
            return false;
        }
        for (int i = 0; i < tld.length(); i++) {
            if (!Character.isLetter(tld.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return identificador + "@" + domini;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Adressa adressa = (Adressa) o;
        return identificador.equals(adressa.identificador) && domini.equals(adressa.domini);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador, domini);
    }

    @Override
    public int compareTo(Adressa altra) {
        return this.toString().compareTo(altra.toString());
    }
}