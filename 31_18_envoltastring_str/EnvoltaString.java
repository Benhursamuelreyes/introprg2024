/* 
 * Nota sobre la darrera comparació ("Renat".equals(ENVOLTAT("RENAT"))):
 * 
 * Aquesta comparació mai podrà ser true perquè estem cridant el mètode equals
 * de la classe String (no el nostre), i la classe String no sap res sobre la
 * nostra classe EnvoltaString. L'String només compararà amb un altre String.
 * 
 * Perquè fos possible, hauríem de sobreescriure el mètode equals a la classe
 * String, però això no és possible perquè String és una classe final que no
 * pot ser modificada.
 * 
 * L'única manera de fer aquesta comparació seria:
 * nom1.equals(envoltaNom2.getValor()) o similar, accedint al valor intern.
*/
    
public class EnvoltaString {
    private String valor;

    public EnvoltaString(String valor) {
        this.valor = valor;
    }

    // Compara amb un altre EnvoltaString (ignorant majúscules/minúscules)
    public boolean equals(EnvoltaString altre) {
        if (this == altre) return true;
        if (altre == null) return false;
        return this.valor != null && this.valor.equalsIgnoreCase(altre.valor);
    }

    // Sobrecàrrega per comparar directament amb un String (ignorant majúscules/minúscules)
    public boolean equals(String altre) {
        return this.valor != null && this.valor.equalsIgnoreCase(altre);
    }

    @Override
    public String toString() {
        return "ENVOLTAT(\"" + valor + "\")";
    }

    
    
    public String getValor() {
        return valor;
    }
}