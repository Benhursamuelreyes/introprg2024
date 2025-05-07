public class EnvoltaString {
    private String valor;

    public EnvoltaString(String valor) {
        this.valor = valor;
    }

    public boolean equals(EnvoltaString altre) {
        if (this == altre) return true;
        if (altre == null) return false;
        return this.valor != null && this.valor.equalsIgnoreCase(altre.valor);
    }

    @Override
    public String toString() {
        return "ENVOLTAT(\"" + valor + "\")";
    }
}
