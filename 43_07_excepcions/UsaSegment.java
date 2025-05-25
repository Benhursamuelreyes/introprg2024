public class UsaSegment {
    public static void main(String[] args) {
        int[] vals = {0, 0, 0, 0}; // x1, y1, x2, y2
        
        for (int i = 0; i < args.length && i < 4; i++) {
            try {
                vals[i] = Integer.parseInt(args[i]);
            } catch (NumberFormatException e) {
                vals[i] = 0;
            }
        }
        
        Punt punt1 = new Punt(vals[0], vals[1]);
        Punt punt2 = new Punt(vals[2], vals[3]);
        
        Segment segment1 = new Segment(punt1, punt2);
        Segment segment2 = new Segment();
        segment2.setP1(segment1.getP2());
        segment2.setP2(segment1.getP1());
        
        System.out.printf("p1: %s%n", punt1);
        System.out.printf("p2: %s%n", punt2);
        System.out.printf("s1: %s s1.longitud: %.2f%n", segment1, segment1.longitud());
        System.out.printf("s2: %s s2.longitud: %.2f%n", segment2, segment2.longitud());
    }
}