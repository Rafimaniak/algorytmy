package org.burbelo.dziel_i_zwyciezaj;

//2.3.1 Rozwiąż ogólny problem plecakowy przy pomocy metody „dziel i zwyciężaj” (patrz podrozdział A.2).

public class Plecak_decyzyjny_dziel_i_zwyciezaj {
    // Obj. (V) i Wartości (W) przedmiotów
    static int[] V = {6, 2, 3, 2, 3, 1};
    static int[] W = {6, 4, 5, 7, 10, 2};
    static int[] mem; // tablica do zapamiętywania wyników

    // Rekurencyjna metoda "dziel i zwyciężaj" dla problemu plecakowego
    static int plecak(int pojemnosc2) {
        // Jeśli pojemność = 0, nie można nic dodać → wartość = 0
        if (pojemnosc2 == 0) return 0;

        // Jeśli wynik dla danej pojemności był już obliczony → zwróć zapamiętany wynik
        if (mem[pojemnosc2] != -1) return mem[pojemnosc2];

        int najlepszy = 0; // najlepsza dotąd znaleziona wartość

        // Próbujemy dodać każdy przedmiot, który się zmieści
        for (int i = 0; i < V.length; i++) {
            if (V[i] <= pojemnosc2) {
                // Jeśli zmieści się przedmiot i, to sprawdzamy wartość:
                // wartość przedmiotu + najlepsza wartość dla (pojemnosc2 - objętość)
                int proba = W[i] + plecak(pojemnosc2 - V[i]);
                // Zapisujemy lepszy wynik
                if (proba > najlepszy)
                    najlepszy = proba;
            }
        }

        // Zapamiętaj wynik (dla przyspieszenia przyszłych obliczeń)
        return mem[pojemnosc2] = najlepszy;
    }

    public static void main(String[] args) {
        int pojemnosc = 10;
        mem = new int[pojemnosc + 1];
        for (int i = 0; i <= pojemnosc; i++) mem[i] = -1; // -1 = nieobliczone

        // Wywołujemy funkcję dla całego plecaka
        System.out.println("Maksymalna wartość: " + plecak(pojemnosc));
    }
}