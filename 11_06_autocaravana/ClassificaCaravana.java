public class ClassificaCaravana {
    public static void main(String[] args) {
        int numero = Integer.parseInt(args[0]);

        if (numero < 50000) {
            System.out.println("econòmica");
        } else if ((numero > 50000) && (numero < 175000)) {
            System.out.println("general");
        }  else {
            System.out.println("de luxe");
        }
    }
}