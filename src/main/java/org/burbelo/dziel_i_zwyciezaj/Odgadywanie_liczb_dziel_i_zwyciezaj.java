package org.burbelo.dziel_i_zwyciezaj;

import java.util.Scanner;

//Zadanie 2.3.2 Jak za pomocą metody „dziel i zwyciężaj” rozwiązać problem odgadywania liczby (patrz podrozdział A.6)
public class Odgadywanie_liczb_dziel_i_zwyciezaj {
    static Scanner sc = new Scanner(System.in);

    // Rekurencyjna metoda zgadywania
    static void zgadnij(int low, int high) {
        int mid = (low + high) / 2; // DZIEL — znajdź środek

        System.out.println("Czy to jest liczba " + mid + "? (TAK / ZA_MAŁA / ZA_DUŻA)");
        String odp = sc.next().toUpperCase();

        if (odp.equals("TAK")) {
            // ZWYCIĘŻAJ — znaleziono rozwiązanie
            System.out.println("Odgadłem! Liczba to: " + mid);
        } else if (odp.equals("ZA_MAŁA")) {
            // DZIEL — przejdź do prawej połowy
            zgadnij(mid + 1, high);
        } else if (odp.equals("ZA_DUŻA")) {
            // DZIEL — przejdź do lewej połowy
            zgadnij(low, mid - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println("Pomyśl liczbę od 0 do 1000.");
        zgadnij(0, 1000);
    }
}
