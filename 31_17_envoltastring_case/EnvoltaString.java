public class EnvoltaString {
    private String valor;

    public EnvoltaString(String valor) {
        this.valor = valor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        EnvoltaString altre = (EnvoltaString) obj;
        return this.valor != null && this.valor.equalsIgnoreCase(altre.valor);
    }

    @Override
    public String toString() {
        return "ENVOLTAT(\"" + valor + "\")";
    }
}
