package Week8.NestedClasses;

import java.util.Iterator;

class Stack {
    private Node head;
    static class Node{
        private int value;
        private Node next;
    }
    void push(int value){
        Node newNode = new Node();
        newNode.value = value;
        newNode.next = head;
        head = newNode;
    }
    class StackIterator implements Iterator<Integer> {
        private Node current;
        public StackIterator(){
            current = head;
        }

        @Override
        public Integer next() {
            int value = current.value;
            current = current.next;
            return value;
        }

        @Override
        public boolean hasNext() {
            return current != null;
        }
    }
}
