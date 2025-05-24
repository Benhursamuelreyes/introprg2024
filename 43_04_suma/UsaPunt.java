public class UsaPunt {
    public static void main(String[] args) {
        int[] vals = {0, 0, 0, 0};
        for (int i = 0; i < args.length && i < 4; i++) {
            try {
                vals[i] = Integer.parseInt(args[i]);
            } catch (NumberFormatException e) {
                vals[i] = 0;
            }
        }
        Punt p1 = new Punt(vals[0], vals[1]);
        Punt p2 = new Punt(vals[2], vals[3]);
        System.out.printf("p1: (%d, %d)%n", p1.getX(), p1.getY());
        System.out.printf("p2: (%d, %d)%n", p2.getX(), p2.getY());
        p1.suma(p2);
        System.out.printf("p1+p2: (%d, %d)%n", p1.getX(), p1.getY());
    }
}