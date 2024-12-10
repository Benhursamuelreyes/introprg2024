import java.security.KeyStore.Entry;

public class ConteDarrer {
    public static void main(String[] args) {
        String textAnterior;
        String text="";

        System.out.println("Introdueix texts (enter sol per finalitzar)");
        textAnterior = Entrada.readLine(); 
        if (!textAnterior.isEmpty()){
            System.out.println("bé");
            text = Entrada.readLine(); 
        }
        
        while (!text.isBlank()) {
            boolean conteUltima = false;
            char ultima = Character.toLowerCase(textAnterior.charAt(textAnterior.length() - 1));
            //aquesta lletra està a text?
            for (int i =0; i< text.length(); i++) {
                char c = Character.toLowerCase(text.charAt(i));
                if (c == ultima) {
                    System.out.println("bé");
                    conteUltima = true;
                    break;
                    
                }
            }
            if (conteUltima){
                textAnterior = text;
                text = Entrada.readLine();
            } else {
                break;
            }

        }
        System.out.println("Adéu");
    }
}
