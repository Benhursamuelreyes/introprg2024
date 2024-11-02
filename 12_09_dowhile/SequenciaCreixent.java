public class SequenciaCreixent {
    public static void main(String[] args) {
        int numCreixent = 0;
        int numAnterior = 0;
        int numActual;

        System.out.println("Introdueix un valor:"); numActual = Integer.parseInt(Entrada.readLine()); numAnterior = numActual;

        do {
            System.out.println("Introdueix un valor");
            numActual = Integer.parseInt(Entrada.readLine());

            if (numActual > numAnterior) {
                numCreixent++;
                numAnterior = numActual;
            }
        } while (numActual > numAnterior);

        System.out.println("Longitud de la següència creixent: " + numCreixent);
    }
}
