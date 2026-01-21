package org.burbelo.dziel_i_zwyciezaj;

public class Silnia_Rekurencyjna {
    public static int silnia(int n) {
        //warunek bazowy
        if (n == 0) {
            return 1;
        }
        //krok rekurencyjny
        else {
            return n * silnia(n - 1);
        }
    }
    public static void main(String[] args) {
        int liczba = 5;
        int wynik = silnia(liczba);
        System.out.println("Silnia z "+ liczba + " wynosi: " + wynik);
    }
}
