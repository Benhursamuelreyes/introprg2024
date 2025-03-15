public class GatRenat {
    private String estat;
    public GatRenat() {
        estat = "estirat";
    }
    public String aixecat() {
        if (estat.equals("aixecat")) {
            return "ja m'aixeco";
        } else {
            estat = "aixecat";
            return "m'aixeco";
        }
    }
    public String seu() {
        if (estat.equals("assegut")) {
            return "ja m'assec";
        } else {
            estat = "assegut";
            return "m'assec";
        }
    }
    public String estirat() {
        if (estat.equals("estirat")) {
            return "ja m'estiro";
        } else {
            estat = "estirat";
            return "m'estiro";
        }
    }
}
