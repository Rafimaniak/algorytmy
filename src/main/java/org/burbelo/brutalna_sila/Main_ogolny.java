package org.burbelo.brutalna_sila;

public class Main_ogolny {
    public static void main(String[] args) {
        int v = 23;
        int[] vp = {6, 2, 3, 2, 3, 1};
        int[] wp = {6, 4, 5, 7, 10, 2};

        int najlepszaWartosc = 0;
        int[] najlepszeIlosci = new int[6];

        for (int b0 = 0; b0 <= v / vp[0]; b0++)
            for (int b1 = 0; b1 <= v / vp[1]; b1++)
                for (int b2 = 0; b2 <= v / vp[2]; b2++)
                    for (int b3 = 0; b3 <= v / vp[3]; b3++)
                        for (int b4 = 0; b4 <= v / vp[4]; b4++)
                            for (int b5 = 0; b5 <= v / vp[5]; b5++) {

                                int[] counts = {b0, b1, b2, b3, b4, b5};
                                int obj = 0;
                                int val = 0;
                                for (int i = 0; i < vp.length; i++) {
                                    obj += counts[i] * vp[i];
                                    val += counts[i] * wp[i];
                                }

                                if (obj <= v) {
                                    if (val > najlepszaWartosc) {
                                        najlepszaWartosc = val;
                                        System.arraycopy(counts, 0, najlepszeIlosci, 0, counts.length);
                                    }
                                }
                            }

        System.out.print("Najlepszy zestaw: {");
        for (int i = 0; i < najlepszeIlosci.length; i++) {
            System.out.print(i + ":" + najlepszeIlosci[i]);
            if (i < najlepszeIlosci.length - 1) System.out.print(", ");
        }
        System.out.println("}");
        System.out.println("Wartość: " + najlepszaWartosc);
    }
}
