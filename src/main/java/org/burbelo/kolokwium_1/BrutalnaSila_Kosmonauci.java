package org.burbelo.kolokwium_1;

public class BrutalnaSila_Kosmonauci {
    public static void main(String[] args) {
        int[][] dziedziny = {
                {1, 0, 0, 1}, // k1: A,D
                {0, 1, 0, 1}, // k2: B,D
                {0, 1, 1, 0}, // k3: B,C
                {1, 1, 0, 0}, // k4: A,B
                {0, 0, 1, 1}, // k5: C,D
                {0, 1, 0, 1}  // k6: B,D
        };

        String[] nazwy = {"k1", "k2", "k3", "k4", "k5", "k6"};

        String najlepszy = "";
        boolean znaleziono = false;

        for (int b0 = 0; b0 <= 1; b0++)
            for (int b1 = 0; b1 <= 1; b1++)
                for (int b2 = 0; b2 <= 1; b2++)
                    for (int b3 = 0; b3 <= 1; b3++)
                        for (int b4 = 0; b4 <= 1; b4++)
                            for (int b5 = 0; b5 <= 1; b5++) {
                                int[] wyb = {b0, b1, b2, b3, b4, b5};

                                int ilu = 0;
                                for (int x : wyb) ilu += x;
                                if (ilu != 4) continue;

                                int A = 0, B = 0, C = 0, D = 0;

                                for (int i = 0; i < 6; i++) {
                                    if (wyb[i] == 1) {
                                        A+= dziedziny[i][0];
                                        B+= dziedziny[i][1];
                                        C+= dziedziny[i][2];
                                        D+= dziedziny[i][3];
                                    }
                                }
                                if (A >= 1 && B >= 1 && C >= 1 && D >= 1) {
                                    najlepszy = "{ ";
                                    if (b0==1) najlepszy += "k1 ";
                                    if (b1==1) najlepszy += "k2 ";
                                    if (b2==1) najlepszy += "k3 ";
                                    if (b3==1) najlepszy += "k4 ";
                                    if (b4==1) najlepszy += "k5 ";
                                    if (b5==1) najlepszy += "k6 ";
                                    najlepszy += " }";
                                    znaleziono = true;
                                    b0=b1=b2=b3=b4=b5=2;
                                }
                            }
        if (znaleziono) {
            System.out.println("Znaleziony zestaw 4 kosmonatów: "+najlepszy);
        } else {
                System.out.println("Brak możliwości 4-osobowej załogi z kwalifikacjami A, B, C, D");
            }
    }
}
