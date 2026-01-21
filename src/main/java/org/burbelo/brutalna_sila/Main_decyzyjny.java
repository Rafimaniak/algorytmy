package org.burbelo.brutalna_sila;

public class Main_decyzyjny {
    public static void main(String[] args) {
        // Dane początkowe
        int v = 10; // pojemność plecaka
        int[] vp = {6, 2, 3, 2, 3, 1}; // objętości
        int[] wp = {6, 4, 5, 7, 10, 2}; // wartości

        int najlepszaWartosc = 0; // największa dotychczasowa wartość
        String najlepszyZestaw = "";

        // Testujemy wszystkie kombinacje (0 lub 1 dla każdego przedmiotu)
        for (int b0 = 0; b0 <= 1; b0++)
            for (int b1 = 0; b1 <= 1; b1++)
                for (int b2 = 0; b2 <= 1; b2++)
                    for (int b3 = 0; b3 <= 1; b3++)
                        for (int b4 = 0; b4 <= 1; b4++)
                            for (int b5 = 0; b5 <= 1; b5++) {

                                int[] coBiore = {b0, b1, b2, b3, b4, b5};
                                int objZestawu = 0;
                                int wartZestawu = 0;

                                for (int i = 0; i < vp.length; i++) {
                                    if (coBiore[i] == 1) { // Zabieram dany przedmiot
                                        objZestawu += vp[i];
                                        wartZestawu += wp[i];
                                    }
                                }

                                // Jeśli mieści się w plecaku
                                if (objZestawu <= v) {
                                    if (wartZestawu > najlepszaWartosc) {
                                        najlepszaWartosc = wartZestawu;
                                        najlepszyZestaw = "{ ";
                                        if (b0 == 1) najlepszyZestaw += "0 ";
                                        if (b1 == 1) najlepszyZestaw += "1 ";
                                        if (b2 == 1) najlepszyZestaw += "2 ";
                                        if (b3 == 1) najlepszyZestaw += "3 ";
                                        if (b4 == 1) najlepszyZestaw += "4 ";
                                        if (b5 == 1) najlepszyZestaw += "5 ";
                                        najlepszyZestaw += "}";
                                    }
                                }
                            }

        System.out.println("Najlepszy zestaw: " + najlepszyZestaw);
        System.out.println("Wartość: " + najlepszaWartosc);
    }
}
