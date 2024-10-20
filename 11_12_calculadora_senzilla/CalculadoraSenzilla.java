/*
 *  programa que hace de una calculadora senzilla.
 */

public class CalculadoraSenzilla {
    public static void main(String[] args) {
        double operand1;
        char operador;
        double operand2;
        double resultat = 0;

        System.out.println("Operand1?");
        operand1 = Integer.parseInt(Entrada.readLine());
        System.out.println("Operador?");
        operador = Entrada.readLine().charAt(0);
        System.out.println("Operand2?");
        operand2 = Integer.parseInt(Entrada.readLine());

        if (operador == '+') {
            resultat = operand1 + operand2;
            System.out.println(operand1 + " + " + operand2 + " = " + resultat);
        } else if (operador == '-') {
            resultat = operand1 - operand2;
            System.out.println(operand1 + " - " + operand2 + " = " + resultat);
        } else if (operador == '*') {
            resultat = operand1 * operand2;
            System.out.println(operand1 + " * " + operand2 + " = " + resultat);
        } else if (operador == '/') {
            if (operand2 == 0) {
                System.out.println("No es pot dividir entre 0");
            } else {
                resultat = operand1 / operand2;
                System.out.println(operand1 + " / " + operand2 + " = " + resultat);
            }
        } else {
            System.out.println("L'operador " + operador + " no està disponible");
        }
    }
}
