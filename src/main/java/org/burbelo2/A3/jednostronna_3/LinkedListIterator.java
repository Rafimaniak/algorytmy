package org.burbelo2.A3.jednostronna_3;

public class LinkedListIterator {
    private ListElem currentElem;

    public LinkedListIterator(LinkedList linkedList) {
        currentElem = linkedList.getFirst();
    }

    public boolean hasNext() {
        if (currentElem == null) return false;
        return currentElem != null;
    }

    public ListElem next() {
        if (currentElem == null) return null;
        ListElem currElem = currentElem;
        currentElem = currentElem.next;
        return currElem;
    }
}
