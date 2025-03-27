/**
 * Compara dues hores i retorna l'operador corresponent
 * Per exemple, si hora1 és menor que hora2, l'operador serà "<". Els
 * altres dos valors possibles són ">" i "=="
 * @param hora1: primera hora a comparar
 * @param hora2: segona hora a comparar
 * @return operador resultant
 */

public class Hora {
    private int hores;
    private int minuts;
    private int segons;

    public Hora() {
        this.hores = 0;
        this.minuts = 0;
        this.segons = 0;
    }

    public Hora(int hores, int minuts, int segons) {
        if (esValida(hores, minuts, segons)) {
            this.hores = hores;
            this.minuts = minuts;
            this.segons = segons;
        } else {
            this.hores = 0;
            this.minuts = 0;
            this.segons = 0;
        }
    }
    public static boolean esValida(int hores, int minuts, int segons) {
        return hores >= 0 && hores < 24 && 
               minuts >= 0 && minuts < 60 && 
               segons >= 0 && segons < 60;
    }

    public int getHores() {
        return hores;
    }

    public int getMinuts() {
        return minuts;
    }

    public int getSegons() {
        return segons;
    }

    public void setHores(int hores) {
        if (hores >= 0 && hores < 24) {
            this.hores = hores;
        }
    }

    public void setMinuts(int minuts) {
        if (minuts >= 0 && minuts < 60) {
            this.minuts = minuts;
        }
    }

    public void setSegons(int segons) {
        if (segons >= 0 && segons < 60) {
            this.segons = segons;
        }
    }

    public void incrementa() {
        if (++segons >= 60) {
            segons = 0;
            if (++minuts >= 60) {
                minuts = 0;
                if (++hores >= 24) {
                    hores =0;
                }
            }
        }
    }

    public void incrementa(int num) {
        if (num < 0) {
            decrementa(-num);
            return;
        }
        int totalSegons = hores * 3600 + minuts * 60 + segons;
        totalSegons += num;
        totalSegons %= 86400; // 24*60*60 = segons en un dia
        if (totalSegons < 0) totalSegons += 86400;
        
        hores = totalSegons / 3600;
        totalSegons %= 3600;
        minuts = totalSegons / 60;
        segons = totalSegons % 60;
    }

    public void decrementa() {
        if (--segons < 0) {
            segons = 59;
            if (--minuts < 0) {
                minuts = 59;
                if (--hores < 0) {
                    hores = 23;
                }
            }
        }
    }

    public void decrementa(int num) {
        if (num < 0) {
            incrementa(-num);
            return;
        }
        
        int totalSegons = hores * 3600 + minuts * 60 + segons;
        totalSegons -= num;
        totalSegons %= 86400; // 24*60*60 = segons en un dia
        if (totalSegons < 0) totalSegons += 86400;
        
        hores = totalSegons / 3600;
        totalSegons %= 3600;
        minuts = totalSegons / 60;
        segons = totalSegons % 60;
    }

    public static int compareTo(Hora hora1, Hora hora2) {
        if (hora1.hores < hora2.hores) {
            return -1;
        }
        if (hora1.hores > hora2.hores) {
            return 1;
        }
        if (hora1.minuts < hora2.minuts) {
            return -1;
        }
        if (hora1.minuts > hora2.minuts) {
            return 1;
        }
        if (hora1.segons < hora2.segons) {
            return -1;
        }
        if (hora1.segons > hora2.segons) {
            return 1;
        }
        return 0;        
    }

    public int compareTo(Hora altre) {
        if (this.hores != altre.hores) {
            return this.hores - altre.hores;
        }
        if (this.minuts != altre.minuts) {
            return this.minuts - altre.minuts;
        }
        return this.segons - altre.segons;
    }

    public Hora duplica() {
        return new Hora(this.hores, this.minuts, this.segons);
    }

    public static Hora duplica(Hora hora) {
        return new Hora(hora.hores, hora.minuts, hora.segons);
    }

    @Override
    public String toString() {
        return String.format("%d:%02d:%02d", hores, minuts, segons);
    }

    private static String composaOperadorComparacio(Hora hora1, Hora hora2) {
        
        int comparacio = hora1.compareTo(hora2);
        if (comparacio < 0) {
            return "<";
        } else if (comparacio > 0) {
            return ">";
        } else {
            return "==";
        }
    }
    
    public static void main(String[] args) {
        Hora hora1 = new Hora();
        Hora hora2 = new Hora(0, 0, 2);
        System.out.printf("Inicialment hora1: %s %s hora2: %s%n",
                hora1,
                composaOperadorComparacio(hora1, hora2),
                hora2);
        System.out.println("Incrementem 1 segon a la primera i decrementem 1 segon a la segona");
        hora1.incrementa();
        hora2.decrementa();
        System.out.printf("Finalment hora1: %s %s hora2: %s%n",
                hora1,
                composaOperadorComparacio(hora1, hora2),
                hora2);
    }    
}
