/*
 * programa que me dice el mes y año
 */

public class MesosAnys {
    public static void main(String args[]) {

        int meses = 0;
        int anys = 0;

        System.out.println("Mes?");
        meses = Integer.parseInt(Entrada.readLine());
        System.out.println("Any?");
        anys = Integer.parseInt(Entrada.readLine());

        int mesAnterior = meses - 1;
        int anyAnterior = anys;
        if (mesAnterior == 0) {
            mesAnterior = 12;
            anyAnterior--;
        }
        int mesSeguent = meses + 1;
        int anySeguent = anys;
        if (mesSeguent == 13) {
            mesSeguent = 1;
            anySeguent++;
        }

        System.out.println("Mes anterior " + mesAnterior + "/" + anyAnterior + " i mes següent " + mesSeguent + "/" + anySeguent);
    }
}
