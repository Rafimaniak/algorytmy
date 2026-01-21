package org.burbelo2.A1._3;

public class A1 {
    static private int[] table;
    private int nElems;

    public A1(int maxSize) {
        table = new int[maxSize];
        nElems = 0;
    }
    public void add(int value) {
        if (nElems >= table.length) {
            int[] temp = new int[2 * table.length];
            for (int i = 0; i < table.length; i++) temp[i] = table[i];
            table = temp;
        }
        table[nElems++] = value;
        nElems++;
    }
    public int get(int index) { return table[index]; }
    public int size() { return nElems; }

    public boolean remove(int index) {
        if (nElems == 0 || index >= nElems || index < 0) return false;
        for (int j = index; j < nElems - 1; j++) table[j] = table[j + 1];
        nElems--;
        return true;
    }
    public int find(int searchElem) {
        for (int i = 0; i < nElems; i++) if (table[i] == searchElem) return i;
        return -1;
    }
    public void print() {
        for (int i = 0; i < nElems; i++) System.out.print(table[i] + " ");
        System.out.println();
    }
    public static void main(String[] args) {
        int maxSize = 2;

        A1 array = new A1(maxSize);

        array.add(11);
        array.add(33);
        array.add(22);
        array.add(44);

        array.print();

        array.remove(1);
        array.print();
        array.remove(1);
        array.print();

        array.add(55);
        array.add(66);

        array.print();

        int elemIndex = array.find(55);
        System.out.println(elemIndex);
    }
}