package org.burbelo.dziel_i_zwyciezaj;

public class PlecakDZ_zajecia {
    static int[] V = {6, 2, 3, 2, 3, 1}; // objętości
    static int[] W = {6, 4, 5, 7, 10, 2}; // wartości

    public static class Plecak {
        int wartosc;
        int[] zestaw = new int[6];
    }

    public static void main(String[] a) {
        Plecak gotowy = plecak(5, 10); // indeks 5, pojemność 10 (lub dowolna)
        System.out.println("Wartość plecaka: " + gotowy.wartosc);
        System.out.print("Wybrane przedmioty: ");
        for (int i = 0; i < gotowy.zestaw.length; i++) {
            if (gotowy.zestaw[i] == 1)
                System.out.print(i + " ");
        }
        System.out.println();
    }

    public static Plecak plecak(int i, int v) {
        Plecak p1, p2;

        // przypadki bazowe
        if (i == 0) {
            Plecak p = new Plecak();
            if (v >= V[0]) {
                p.wartosc = W[0];
                p.zestaw[0] = 1;
            }
            return p;
        }

        // bez i-tego przedmiotu
        p1 = plecak(i - 1, v);

        if (v < V[i]) {
            // nie zmieści się i-ty przedmiot
            return p1;
        } else {
            // z i-tym przedmiotem
            p2 = plecak(i - 1, v - V[i]);

            p2.zestaw[i] = 1;
            p2.wartosc += W[i];

            // wybór lepszego
            if (p1.wartosc > p2.wartosc)
                return p1;
            else
                return p2;
        }
    }
}
