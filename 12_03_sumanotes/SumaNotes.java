/*
 * Programa que suma las notas del alumno en cuestion,
 * para ello te pedirá las notas, si la nota es superior a
 * 100 el bucle se corta y te dará el resultado.
 */

public class SumaNotes {
    public static void main(String[] args) {
        int nota = 0;

        System.out.println("Introdueix una nota");
            nota = Integer.parseInt(Entrada.readLine());

        while (nota >= 0 && nota <= 100) {
            int suma = 0;

            System.out.println("Introdueix una nota");
            nota = Integer.parseInt(Entrada.readLine());

            if (nota >= 0) {        
                suma = suma + nota;
            }
        }
        if (nota >= 0 && nota <= 100) {
            System.out.println("La suma de les notes vàlides és " + nota);
        } else {
            System.out.println("La suma de les notes vàlides és 0");
        }
    }
}
