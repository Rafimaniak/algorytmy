package org.burbelo.algorytmy_zachlanne;

public class AZ_Plecak {
    final static int[] V = {6, 2, 3, 2, 3, 1}; // objętości
    final static int[] W = {6, 4, 5, 7, 10, 2}; // wartości
    final static int N = 6; // liczba przedmiotów
    final static int MAX_V = 10; // objętość plecaka

    // --- Pakowanie najcenniejszych przedmiotów ---
    public static void pakujCenne() {
        int[] zestaw = new int[N];
        int sumaV = 0;

        // kopiujemy indeksy do sortowania
        Integer[] indeksy = new Integer[N];
        for (int i = 0; i < N; i++) indeksy[i] = i;

        // sortujemy malejąco wg wartości W
        java.util.Arrays.sort(indeksy, (a, b) -> Integer.compare(W[b], W[a]));

        for (int i = 0; i < N; i++) {
            int idx = indeksy[i];
            if (sumaV + V[idx] <= MAX_V) {
                zestaw[idx] = 1;
                sumaV += V[idx];
            }
        }

        // wypisz wynik
        int wartosc = 0;
        System.out.print("Najcenniejsze przedmioty: ");
        for (int i = 0; i < N; i++) {
            if (zestaw[i] == 1) {
                System.out.print(i + " ");
                wartosc += W[i];
            }
        }
        System.out.println("\nWartość zestawu: " + wartosc + ", objętość: " + sumaV);
        System.out.println("--------------------------------------------------");
    }

    // --- Pakowanie najmniejszych przedmiotów ---
    public static void pakujMale() {
        int[] zestaw = new int[N];
        int sumaV = 0;

        // kopiujemy indeksy do sortowania
        Integer[] indeksy = new Integer[N];
        for (int i = 0; i < N; i++) indeksy[i] = i;

        // sortujemy rosnąco wg objętości V
        java.util.Arrays.sort(indeksy, (a, b) -> Integer.compare(V[a], V[b]));

        for (int i = 0; i < N; i++) {
            int idx = indeksy[i];
            if (sumaV + V[idx] <= MAX_V) {
                zestaw[idx] = 1;
                sumaV += V[idx];
            }
        }

        // wypisz wynik
        int wartosc = 0;
        System.out.print("Najmniejsze przedmioty: ");
        for (int i = 0; i < N; i++) {
            if (zestaw[i] == 1) {
                System.out.print(i + " ");
                wartosc += W[i];
            }
        }
        System.out.println("\nWartość zestawu: " + wartosc + ", objętość: " + sumaV);
        System.out.println("--------------------------------------------------");
    }

    // --- Pakowanie wg stosunku wartość/objętość (zachłanne) ---
    public static void pakujOptymalne() {
        float[] pomocnicza = new float[N];
        int[] zestaw = new int[N];

        for (int i = 0; i < V.length; i++) {
            pomocnicza[i] = (float) W[i] / V[i];
        }

        int zestawV = 0;
        int licznik = 0;
        while (licznik < N) {
            float najlepszyWynik = -1;
            int miejsce = -1;
            for (int i = 0; i < V.length; i++) {
                if (zestaw[i] == 0 && pomocnicza[i] > najlepszyWynik) {
                    najlepszyWynik = pomocnicza[i];
                    miejsce = i;
                }
            }
            licznik++;
            if (miejsce == -1) break; // koniec

            if (zestawV + V[miejsce] <= MAX_V) {
                zestaw[miejsce] = 1;
                zestawV += V[miejsce];
            }
        }

        int wartosc = 0;
        System.out.print("Najlepszy stosunek W/V: ");
        for (int i = 0; i < V.length; i++) {
            if (zestaw[i] == 1) {
                System.out.print(i + " ");
                wartosc += W[i];
            }
        }
        System.out.println("\nWartość zestawu: " + wartosc + ", objętość: " + zestawV);
        System.out.println("--------------------------------------------------");
    }

    public static void main(String[] args) {
        pakujCenne();
        pakujMale();
        pakujOptymalne();
    }
}
