package org.burbelo.dziel_i_zwyciezaj;

import java.util.*;
import java.lang.*;

public class dwumian_newtona
{
    // Funkcja do obliczania dwumianu Newtona metodą rekurencyjną
    public static int Newton( int n, int k )
    {
        // Warunki bazowe
        if (k == 0 || k == n) {
            return 1;
        }
        // Warunek dla przypadków, gdy k > n lub k < 0
        if (k < 0 || k > n) {
            return 0;
        }

        return Newton(n -1, k - 1) + Newton(n - 1, k);
    }

    public static void main (String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj N: ");
        int n = scanner.nextInt();
        System.out.print("Podaj K: ");
        int k = scanner.nextInt();

        int wynik = Newton(n, k);

        System.out.println("Dwumian Newtona C(" + n + ", " + k + ") wynosi: " + wynik);
    }
}
