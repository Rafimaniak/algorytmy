package org.burbelo2.C;

import java.util.Random;

public class Babelkowe {
    private static int[] table;
    private static int N = 10;

    public static void main(String[] args) {
        table = new int[N];

        // Wypelnienie tablicy losowymi wartosciami
        Random rand = new Random();
        for (int i = 0; i < table.length; i++) {
            table[i] = rand.nextInt(100);
        }

        System.out.println("Przed sortowaniem:");
        print();

        bubbleSort();  // sortowanie babelkowe

        System.out.println("Po sortowaniu:");
        print();
    }

    public static void bubbleSort() //Sortowanie bąbelkowe
    {
        for (int i = table.length - 1; i > 0; i--)   // petla zewnetrzna (malejaca)
        {
            for (int j = 0; j < i; j++)        // petla wewnetrzna (rosnaca)
            {
                if (table[j] > table[j + 1])       // zla kolejnosc?
                {
                    swap(j, j + 1);     // no to zamiana
                }
            }
        }
    }

    public static void swap(int one, int two) //Zamiana elementow tablicy
    {
        int temp = table[one];
        table[one] = table[two];
        table[two] = temp;
    }

    public static void print() {
        for (int i = 0; i < table.length; i++) {
            System.out.print(table[i] + " ");
        }
        System.out.println();
    }
}