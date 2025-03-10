#####################################
Anotacions sobre múltiples instàncies
#####################################

* Autor/a: Ben-hur Reyes

* Data: 10/03/2025

Introducció
===========

En aquest exercici incloc les meves anotacions sobre el tema de *múltiples
instàncies* dins de la *programació orientada a objectes*.

Les anotacions responen a diferents preguntes sobre aquest codi:

::

    01    public class GatRenat {
    02        int vides = 7;   // vides disponibles del gat Renat
    03
    04        public static void main(String[] args) {
    05            GatRenat renatI;
    06            renatI = new GatRenat();               // crea un primer gat Renat
    07            System.out.println("El gat Renat I té  " + renatI.vides + " vides");
    08
    09            GatRenat renatII = new GatRenat();     // crea un segon gat Renat!
    10            System.out.println("El gat Renat II té " + renatII.vides + " vides");
    11
    12            renatI.vides++;
    13            System.out.println("El gat Renat I té  " + renatI.vides + " vides");
    14            System.out.println("El gat Renat II té " + renatII.vides + " vides");
    15
    16            renatII = renatI; // atenció: la instància de Renat II es perd!
    17            System.out.println("El gat Renat I té  " + renatI.vides + " vides");
    18            System.out.println("El gat Renat II té " + renatII.vides + " vides");
    19
    20            renatI.vides++;
    21            System.out.println("El gat Renat I té  " + renatI.vides + " vides");
    22            System.out.println("El gat Renat II té " + renatII.vides + " vides");
    23        }
    24    }

Pregunta 1. Sortida
===================

La sortida en executar el programa anterior és:

::

    $ java GatRenat
    El gat Renat I té  7 vides  
    El gat Renat II té 7 vides  
    El gat Renat I té  8 vides  
    El gat Renat II té 7 vides  
    El gat Renat I té  8 vides  
    El gat Renat II té 8 vides  
    El gat Renat I té  9 vides  
    El gat Renat II té 9 vides  

Pregunta 2. Memòria
===================

La memòria que ocupa, com a mínim, una instància de ``GatRenat`` és de 12 bytes.

Baso els meus càlculs en suposant una JVM de 32 bits: 8 bytes de capçalera + 4 bytes per a l'enter vides.


Pregunta 3. Fins la línia 5
===========================

El nombre d'instànces de ``GatRenat`` tot just executat el codi fins la línia 5 (inclosa) és 0 (només es declara la variable renatI, no es crea cap objecte).

Pregunta 4. Fins la línia 6
===========================

El nombre d'instànces de ``GatRenat`` tot just executat el codi fins la línia 6 (inclosa) és 1 (es crea renatI amb new GatRenat()).

Pregunta 5. Fins la línia 9
===========================

El nombre d'instànces de ``GatRenat`` tot just executat el codi fins la línia 9 (inclosa) és 2 (s'afegeix renatII com una segona instància).

Pregunta 6. Vides iguals a 7 i 10
=================================

Les línies 7 i 10 mostren les mateixes vides pels gats Renat I i Renat II,
perquè les dues instàncies s'inicialitzen amb vides = 7

Pregunta 7. Vides diferents a 13 i 14
=====================================

Les línies 13 i 14 mostren diferent nombre de vides pels gats Renat I i
Renat II, perquè Perquè renatI.vides++ (línia 12) incrementa les vides de renatI a 8, mentre renatII roman amb 7.

Pregunta 8. El comentari de la línia 16
=======================================

Penso que el comentari de la línia 16 vol dir El comentari indica que l'objecte original de renatII (creat a la línia 9) deixa de tenir referències i es pot eliminar per el Garbage Collector.

Pregunta 9. Vides iguals a 17 i 18
==================================

Les línies 17 i 18 mostren les mateixes vides pels gats Renat I i Renat
II, perquè renatII apunta a la mateixa instància que renatI després de la línia 16. Totes dues variables comparteixen el mateix estat.

Pregunta 10. Vides iguals a 21 i 22
===================================

Les línies 21 i 22 mostren les mateixes vides pels gats Renat I i Renat II
malgrat la instrucció de la línia 20, perquè Com renatI i renatII apunten al mateix objecte, l'increment a renatI.vides (línia 20) afecta a ambdues variables.

Pregunta 11. Nombre d'instàncies
================================

El nombre d'instàncies hi ha quan s'executa la línia 20 és Nombre d'instàncies a la línia 20: 1 (l'objecte original de renatII ja no té referències; només queda l'objecte de renatI).

La raó és Raó: Després de renatII = renatI (línia 16), l'únic objecte accessible és el de renatI. L'altre es perd i és candidat per al Garbage Collector.

