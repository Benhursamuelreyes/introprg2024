/*
 * Aquest repte consisteix en desenvolupar un programa anomenat 
 * TrobaMesProxim, que començarà demanant un valor (l'àncora) i després un
 * seguit de nombres. Finalment el programa indicarà quin dels nombres 
 * -introduïts és més pròxim a l'àncora. 
 */

public class TrobaMesProxim {
    public static void main(String[] args) {
        //variables 
        int ancora = 0;
        int valor = 0;
        int mesProxim;
        int distancia;
        int minimaDistancia = 0;
        // llegir ancora
        System.out.println("Introdueix l'àncora");
        ancora = Integer.parseInt(Entrada.readLine());
        if (ancora <= 0) {
            System.out.println("Àncora no vàlida");
            return;
        }
        //llegir valor
        System.out.println("Introdueix un valor");
        valor = Integer.parseInt(Entrada.readLine()); 
        //iniciar tractament
        mesProxim = valor;

        while (valor >= 0) {
            //tracta element
            if (valor > 0) {
                distancia = Math.abs(valor - ancora); 
                if (distancia < minimaDistancia || (distancia == minimaDistancia && valor < mesProxim)) {
                    minimaDistancia = distancia; mesProxim = valor; 
                }
            }
            //avançar
            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
            mesProxim = valor;
        }
        if (mesProxim == -1) {
         System.out.println("No s'ha introduït cap valor positiu");
        } else {
            System.out.println("El valor introduït més pròxim a " + ancora + " és " + mesProxim); 
        }
    }
}