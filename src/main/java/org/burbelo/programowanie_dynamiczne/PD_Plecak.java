package org.burbelo.programowanie_dynamiczne;

public class PD_Plecak {

    final static int[] V = {6, 2, 3, 2, 3, 1}; // objętości
    final static int[] W = {6, 4, 5, 7, 10, 2}; // wartości
    final static int N = V.length;
    final static int MAX_V = 10; // pojemność plecaka

    public static void main(String[] args) {
        rozwiazPlecak();
    }

    public static void rozwiazPlecak() {
        // dp [i][v] = maksymalna wartość możliwa z pierwszych i przedmiotów o objętości v
        int[][] dp = new int[N + 1][MAX_V + 1];
        boolean[][] decyzja = new boolean[N + 1][MAX_V + 1]; // do odtworzenia rozwiązania

        for (int i = 1; i <= N; i++) {
            for (int v = 0; v <= MAX_V; v++) {
                // przypadek 1: nie bierzemy i-tego przedmiotu
                dp[i][v] = dp[i - 1][v];

                // przypadek 2: bierzemy i-ty przedmiot, jeśli się mieści
                if (V[i - 1] <= v) {
                    int nowaWartosc = dp[i - 1][v - V[i - 1]] + W[i - 1];
                    if (nowaWartosc > dp[i][v]) {
                        dp[i][v] = nowaWartosc;
                        decyzja[i][v] = true;
                    }
                }
            }
        }

        // ---- REKONSTRUKCJA ZESTAWU ----
        int v = MAX_V;
        int[] zestaw = new int[N];
        for (int i = N; i >= 1; i--) {
            if (decyzja[i][v]) {
                zestaw[i - 1] = 1;
                v -= V[i - 1];
            }
        }

        System.out.print("Najlepszy zestaw przedmiotów: ");
        int sumaV = 0, sumaW = 0;
        for (int i = 0; i < N; i++) {
            if (zestaw[i] == 1) {
                System.out.print(i + " ");
                sumaV += V[i];
                sumaW += W[i];
            }
        }

        System.out.println("\nWartość zestawu: " + sumaW + ", objętość: " + sumaV);
        System.out.println("--------------------------------------------------");
    }
}
