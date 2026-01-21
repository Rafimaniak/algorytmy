package org.burbelo.kolokwium_1;

public class AlgorytmyZachlannePlecak {
    final static int[] V = {6, 2, 3, 2, 3, 1};
    final static int[] W = {6, 4 ,5, 7, 10, 2};
    final static int N = 6;
    final static int MAV_V = 10;

    // Pakowanie najcenniejszych przedmiotów
    public static void pakujCenne() {
        int[] zestaw = new int[N];
        int sumaV = 0;

        // kopiujemy indeksy do sortowania
        Integer[] indeksy = new Integer[N];
        for (int i = 0; i < N; i++) indeksy[i] = i;

        java.util.Arrays.sort(indeksy, (a, b) -> Integer.compare(W[b], W[a]));

        for (int i = 0; i < N; i++) {
            int idx = indeksy[i];
            if (sumaV + V[idx] <= MAV_V) {
                zestaw[idx] = 1;
                sumaV += V[idx];
            }
        }

        //wypisz wynik
        int wartosc = 0;
        System.out.print("Najcenniejsze przedmioty: ");
        for (int i = 0; i < N; i++) {
            if (zestaw[i] == 1) {
                System.out.print(i + " ");
                wartosc += W[i];
            }
        }
        System.out.println("\nWartość zestawu: " + wartosc + ", objętość: " + sumaV);
        System.out.println("----------------------------------------------");
    }
    public static void main(String[] args) {
        pakujCenne();
    }
}
