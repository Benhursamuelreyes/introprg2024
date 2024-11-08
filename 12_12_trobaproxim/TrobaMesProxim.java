/*
 * Aquest repte consisteix en desenvolupar un programa anomenat 
 * TrobaMesProxim, que començarà demanant un valor (l'àncora) i després un
 * seguit de nombres. Finalment el programa indicarà quin dels nombres 
 * -introduïts és més pròxim a l'àncora. 
 */

public class TrobaMesProxim {
    public static void main(String[] args) {
        int valor;
        int mesProxim = -1;
        int minimaDistancia = Integer.MAX_VALUE;
        int distancia;

        System.out.println("Introdueix l'àncora");
        int ancora = Integer.parseInt(Entrada.readLine());
        
        if (ancora <= 0) {
            System.out.println("Àncora no vàlida");
            return; 
        }
        System.out.println("Introdueix un valor");
        valor = Integer.parseInt(Entrada.readLine());

        if (valor < ancora) {
            distancia = ancora - valor;
        } else {
            distancia = valor - ancora;
        }

        while (valor >= 0) {
            if (distancia < minimaDistancia || (distancia == minimaDistancia && valor < mesProxim)) {
                minimaDistancia = distancia;
                mesProxim = valor;
            }
            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
            if (valor < ancora) {
                distancia = ancora - valor;
            } else {
                distancia = valor - ancora;
            }
        }
        if (mesProxim < 0) {
            System.out.println("No s'ha introduït cap valor positiu");
        }
        if (mesProxim >= 0) {
            System.out.println("El valor introduït més pròxim a " + ancora + " és " + mesProxim);
        }
    }
}