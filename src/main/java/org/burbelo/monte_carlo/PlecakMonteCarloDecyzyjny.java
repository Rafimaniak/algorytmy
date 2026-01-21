package org.burbelo.monte_carlo;

import java.util.Random;

public class PlecakMonteCarloDecyzyjny {

    // Dane z tabeli A.1
    static int[] V = {6, 2, 3, 2, 3, 1};  // objętości
    static int[] W = {6, 4, 5, 7, 10, 2};  // wartości
    static int POJEMNOSC = 10;

    public static void main(String[] args) {
        Random rand = new Random();
        int najlepszaWartosc = 0;
        boolean[] najlepszyZestaw = new boolean[W.length];

        int liczbaProb = 100000; // liczba losowych prób

        for (int i = 0; i < liczbaProb; i++) {
            boolean[] zestaw = new boolean[W.length];
            int wartosc = 0;
            int objetosc = 0;

            // losowe pakowanie
            for (int j = 0; j < W.length; j++) {
                zestaw[j] = rand.nextBoolean();
                if (zestaw[j]) {
                    wartosc += W[j];
                    objetosc += V[j];
                }
            }

            // sprawdzenie, czy mieści się w plecaku
            if (objetosc <= POJEMNOSC && wartosc > najlepszaWartosc) {
                najlepszaWartosc = wartosc;
                najlepszyZestaw = zestaw.clone();
            }
        }

        System.out.print("Najlepszy zestaw przedmiotów: ");
        for (int i = 0; i < najlepszyZestaw.length; i++) {
            if (najlepszyZestaw[i]) System.out.print(i + " ");
        }
        System.out.println("\nMaksymalna wartość: " + najlepszaWartosc);
    }
}
