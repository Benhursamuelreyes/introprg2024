import java.security.KeyStore.Entry;

public class ConteDarrer {
    public static void main(String[] args) {
        String textAnterior;
        String text="";
        char contador = '\0';

        System.out.println("Introdueix texts (enter sol per finalitzar)");
        textAnterior = Entrada.readLine(); 
        if (!text.isEmpty()){
            System.out.println("bé");
            text = Entrada.readLine(); 
        }
        
        while (!text.isBlank()) {
            char ultima = Character.toLowerCase(textAnterior.charAt(text.length() - 1));
            //aquesta lletra està a text?


            textAnterior = text;
            text = Entrada.readLine();

        }
        System.out.println("Adéu");
    }
}
