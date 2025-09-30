package org.example;

public class Pila<T> {
    private Nodo<T> top;
    private int size;

    public Pila() {
        top = null;
        size = 0;
    }

    public void push(T value) {
        Nodo<T> newNodo = new Nodo<>(value);
        newNodo.next = top;
        top = newNodo;
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            return null;
        }
        T value = top.data;
        top = top.next;
        size--;
        return value;
    }

    public T peek() {
        return isEmpty() ? null : top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}
