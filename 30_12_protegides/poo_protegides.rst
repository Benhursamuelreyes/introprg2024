##########################################
Anotacions sobre les propietats protegides
##########################################

* Autor/a: Ben-hur Reyes

* Data: 12/03/2025


Introducció
===========

En aquest exercici incloc les meves anotacions sobre el tema de
*propietats protegides* dins de la *programació orientada a objectes*.

Considerarem la nova versió de ``GatRenat``::


::

    01   public class GatRenat {
    02       private int vides = 7;
    03       public int getVides() {  //  retorna el nombre de vides
    04           return vides;
    05       }
    06       public void setVides(int novesVides) {   // modifica el nombre de vides si ens donen un de vàlid
    07           if (novesVides >= 0) {
    08               vides = novesVides;
    09           }
    10       }
    11   }


Pregunta 1. L'accés de sempre
=============================

Si ``UsaGatRenat`` fos:

::

       public class UsaGatRenat {
           public static void main(String[] args) {
               GatRenat renat = new GatRenat();
               System.out.println("El gat Renat té " + renat.vides + " vides");
           }
       }

Ens trobem que no compila i dóna un error de tipus vides has private access in GatRenat.

Penso que passa perquè El camp vides està declarat com a private a la classe GatRenat, el que significa que només es pot accedir des de dins de la mateixa classe.

Pregunta 2. Un nou accés
========================

En modificar el codi de ``UsaGatRenat`` com:

::

     public class UsaGatRenat {
         public static void main(String[] args) {
             GatRenat renat = new GatRenat();
             System.out.println("El gat Renat té " + renat.getVides() + " vides");
         }
     }

La diferència respecte a la versió de la pregunta anterior és que ara s'utilitza el mètode públic getVides() per accedir al valor de vides.

El resultat ara és El programa compila i mostra: El gat Renat té 7 vides

Penso que passa això perquè El mètode getVides() és públic, per la qual cosa qualsevol classe pot invocar-lo per obtenir el valor de vides.

Pregunta 3. Canviant valor
==========================

Per què des del ``main()`` de ``UsaGatRenat`` poguem dir que ``renat`` té
5 vides, cal fer 

El codi de ``UsaGatRenat`` seria:

::

    public class UsaGatRenat {
        public static void main(String[] args) {
            GatRenat renat = new GatRenat();
            renat.setVides(5);  // Assigna 5 vides
            System.out.println("El gat Renat té " + renat.getVides() + " vides");
        }
    }

La sortida en executar-lo seria:

:: 

    $ java UsaGatRenat
    El gat Renat té 5 vides


La meva explicació de perquè això és així és El mètode setVides() permet modificar el valor de vides si el nou valor és vàlid (≥ 0).


Pregunta 4. Un valor absurd
===========================

En intentar assignar de la manera anterior -12 en comptes de 5 vides, ens
trobem que 

El codi seria:

::

    public class UsaGatRenat {
        public static void main(String[] args) {
            GatRenat renat = new GatRenat();
            renat.setVides(-12);  // Intenta assignar -12 vides
            System.out.println("El gat Renat té " + renat.getVides() + " vides");
        }
    }


La sortida en executar-lo seria:

:: 

    $ java UsaGatRenat
    El gat Renat té 7 vides


La meva explicació de perquè això és així és El mètode setVides() no assigna valors negatius, per la qual cosa vides roman amb el valor inicial (7).


Pregunta 5. I des de ``GatRenat``?
==================================

He experimentat com es comporta ``private`` des del ``main()`` del propi
``GatRenat``. En concret, he provat:

::

   public class GatRenat {
       private int vides = 7;
       public int getVides() {  //  retorna el nombre de vides
           return vides;
       }
       public void setVides(int novesVides) {   // modifica el nombre de vides si ens donen un de vàlid
           if (novesVides >= 0) {
               vides = novesVides;
           }
       }
       public static void main(String[] args) {
           GatRenat renat = new GatRenat();
           renat.vides = -12;
           System.out.println("El gat Renat té " + renat.vides + " vides");
       }
   }

En intentar compilar i executar aquesta versió em trobo què El programa compila i mostra: El gat Renat té -12 vides

Comparant-lo amb el que passava a la pregunta 1, veiem que A diferència de UsaGatRenat, aquí sí es pot accedir directament a vides perquè el codi està dins de la mateixa classe (GatRenat).

La meva explicació és  Els camps private només són accessibles des de dins de la classe on es defineixen.

Pregunta 6. Valors absurds novament
===================================

Un cop hem vist el funcionament d'aquesta versió de ``GatRenat``, ens
podem fer la següent pregunta:

    És possible posar un valor absurd a les vides d'una instància de
    GatRenat sense modificar el programa ``GatRenat.java``?

La meva resposta és no perquè el camp vides és private i només es pot modificar a través del mètode setVides(), que valida que el valor sigui ≥ 0.

Pregunta 7. públic i privat
===========================

La meva idea del paper que juguen les paraules ``public`` i ``private`` a
les propietats d'una classe és

public: Qualsevol classe pot accedir.

private: Només es pot accedir des de dins de la mateixa classe.



Pregunta 8. Només *getter*
==========================

Aquesta implementació de ``GatRenat`` disposa de *getter* i de *setter*.
Aquests venen definits pels mòduls getVides() i setVides().

En cas que ``GatRenat`` només disposés de *getter*, el resultat seria No es podria modificar vides des de fora de la classe.

En canvi, si només en tingués *setter* el que passaria és No es podria llegir el valor de vides des de fora de la classe.

Finalment, si no en tingués cap dels dos, ens trobaríem que No es podria accedir a vides des de fora de la classe.


Pregunta 9. Diferències amb els mòduls ja coneguts
==================================================

Els mòduls ``getVides()`` i ``setVides()`` tenen una definició
lleugerament diferent als mòduls que hem declarat abans del tema de POO.
En concret els mòduls getVides() i setVides() són una forma més estructurada i segura de gestionar l'accés i la modificació de les dades