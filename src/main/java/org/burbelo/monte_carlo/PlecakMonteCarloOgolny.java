package org.burbelo.monte_carlo;

import java.util.Random;

public class PlecakMonteCarloOgolny {

    // Dane z tabeli A.2
    static int[] V = {6, 2, 3, 2, 3, 1};  // objętości
    static int[] W = {6, 4, 5, 7, 10, 2};  // wartości
    static int POJEMNOSC = 23;

    public static void main(String[] args) {
        Random rand = new Random();
        int najlepszaWartosc = 0;
        int[] najlepszyZestaw = new int[W.length];

        int liczbaProb = 50000; // liczba losowych prób

        for (int i = 0; i < liczbaProb; i++) {
            int[] zestaw = new int[W.length];
            int wartosc = 0;
            int objetosc = 0;

            // losowo wybieramy ile egzemplarzy każdego przedmiotu
            for (int j = 0; j < W.length; j++) {
                zestaw[j] = rand.nextInt(POJEMNOSC / V[j] + 1);
                wartosc += zestaw[j] * W[j];
                objetosc += zestaw[j] * V[j];
            }

            if (objetosc <= POJEMNOSC && wartosc > najlepszaWartosc) {
                najlepszaWartosc = wartosc;
                najlepszyZestaw = zestaw.clone();
            }
        }

        System.out.println("Najlepszy zestaw:");
        for (int i = 0; i < najlepszyZestaw.length; i++) {
            System.out.println("Przedmiot " + (i + 1) + ": " + najlepszyZestaw[i] + " szt.");
        }
        System.out.println("Maksymalna wartość: " + najlepszaWartosc);
    }
}

