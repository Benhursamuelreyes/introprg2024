/*
 * Aquest repte consisteix en desenvolupar un programa anomenat 
 * TrobaMesProxim, que començarà demanant un valor (l'àncora) i després un
 * seguit de nombres. Finalment el programa indicarà quin dels nombres 
 * -introduïts és més pròxim a l'àncora. 
 */

public class TrobaMesProxim {
    public static void main(String[] args) {        
        System.out.println("Introdueix l'àncora:");
        int ancora = Integer.parseInt(Entrada.readLine());
        
        if (ancora <= 0) {
            System.out.println("Àncora no vàlida");
            return; 
        }

        int valor;
        int mesProxim = -1;
        int minimaDistancia = Integer.MAX_VALUE;

        while (true) {
            System.out.println("Introdueix un valor:");
            valor = Integer.parseInt(Entrada.readLine());
            
            if (valor < 0) {
                break;
            }

            if (valor > 0) {
                int distancia = Math.abs(valor - ancora);
                
                if (distancia < minimaDistancia || (distancia == minimaDistancia && valor < mesProxim)) {
                    minimaDistancia = distancia;
                    mesProxim = valor;
                }
            }
        }    
        if (mesProxim == -1) {
            System.out.println("No s'ha introduït cap valor positiu");
        } else {
            System.out.println("El valor introduït més pròxim a " + ancora + " és " + mesProxim);
        }
    }
}