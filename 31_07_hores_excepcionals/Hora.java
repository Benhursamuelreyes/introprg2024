/*
 * Toca fer una nova versió de la classe Hora. En aquesta ocasió farem ús del mecanisme d'excepcions.

 @startuml
 hide circle
 skinparam monochrome true
 skinparam classAttributeIconSize 0

 class Hora {
    -hores
    -minuts
    -segons
    +Hora()
    +Hora(hores, minuts, segons)
    +getHores(): int
    +getMinuts(): int
    +getSegons(): int
    +setHores(int)
    +setMinuts(int)
    +setSegons(int)
    +toString(): String
 }
 @enduml

Afegeix el control d'errors amb excepcions allà on els usuaris de la classe puguin passar-li valors no vàlids. Els setters ara retornaran void.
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

    public Hora(int hores, int minuts, int segons) throws Exception {
        setHores(hores);
        setMinuts(minuts);
        setSegons(segons);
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

    public void setHores(int hores) throws Exception {
        if (hores < 0 || hores > 23) {
            throw new Exception("hores fora de rang: " + hores);
        }
        this.hores = hores;
    }

    public void setMinuts(int minuts) throws Exception {
        if (minuts < 0 || minuts > 59) {
            throw new Exception("minuts fora de rang: " + minuts);
        }
        this.minuts = minuts;
    }
    
    public void setSegons(int segons) throws Exception {
        if (segons < 0 || segons > 59) {
            throw new Exception("segons fora de rang: " + segons);
        }
        this.segons = segons;
    }

    @Override
    public String toString() {
        return String.format("%d:%02d:%02d", hores, minuts, segons);
    }
}
