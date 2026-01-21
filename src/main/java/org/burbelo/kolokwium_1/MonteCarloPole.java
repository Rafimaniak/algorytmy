package org.burbelo.kolokwium_1;

import java.util.Random;

public class MonteCarloPole {
    public static void main(String[] args) {
        int liczba_losowan = 100;
        Random losuj = new Random();
        float suma = 0;

        for (int i = 0; i < liczba_losowan; i++) {
            float x = losuj.nextFloat();       // losujemy x w [0,1]
            float y = x * x;                   // y = x^2
            suma += y;
        }

        float pole = suma / liczba_losowan;   // średnia wartości y
        System.out.println("Pole pod krzywą y=x^2 w [0,1] wynosi około: " + pole);
    }
}
