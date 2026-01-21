package org.burbelo.programowanie_dynamiczne;

public class PD_Newton {
    public static void main(String[] args) {
        System.out.println(newton(9, 6));  // Wartości testowe
    }

    public static int newton(int n, int k) {
        // Tablica powinna mieć rozmiar (n+1) x (k+1)
        int[][] tab = new int[n+1][k+1];

        // Wypełnianie tablicy zgodnie z zasadami współczynników Newtona
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= Math.min(i, k); j++) { // Tylko do min(i, k) bo poza tymi wartościami nie ma sensu
                if (j == 0 || j == i) {
                    tab[i][j] = 1;  // Pierwsza kolumna i główna przekątna są ustawione na 1
                } else {
                    tab[i][j] = tab[i-1][j-1] + tab[i-1][j];  // Inaczej: suma z dwóch poprzednich komórek
                }
            }
        }

        // Zwrócenie współczynnika Newtona dla (n, k)
        return tab[n][k];
    }
}
