package com.example.queueImplementations;

import java.util.NoSuchElementException;

public class MyDeque<T> {
    private static final int DEFAULT_CAPACITY = 8;
    private Object[] elements;
    private int size;
    private int head;
    private int tail;


    public MyDeque() {
        elements = new Object[DEFAULT_CAPACITY];
        size = 0;
        head = 0;
        tail = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void push(T element) {
        addFirst(element);
    }

    public T peek() {
        return peekFirst();
    }

    public T pop() {
        return removeFirst();
    }

    private void resize() {
        Object[] newArray = new Object[elements.length * 2];
        for (int i = 0; i < size(); i++) {
            newArray[i] = elements[(head + i) % elements.length];
        }
        elements = newArray;
        head = 0;
        tail = size;
    }

    public void clear() {
        while (!isEmpty()) {
            pop();
        }
    }

    public void addLast(T element) {
        if (element == null) {
            throw new NullPointerException();
        }
        if(elements.length == size){
            resize();
        }
        elements[tail] = element;
        tail = (tail + 1) % elements.length;
        size++;
    }

    public void addFirst(T element) {
        if (element == null) {
            throw new NullPointerException();
        }
        if(elements.length == size){
            resize();
        }
        head = (head - 1 + elements.length) % elements.length;
        elements[head] = element;
        size++;
    }

    public T peekFirst() {
        if (isEmpty()) {
            return null;
        }
        return (T) elements[head];

    }

    public T peekLast() {
        if (isEmpty()) {
            return null;
        }
        return (T) elements[(tail - 1 + elements.length) % elements.length];
    }

    public T removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        T temp = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return temp;
    }

    public T removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        tail = (tail - 1 + elements.length) % elements.length;
        T temp = (T) elements[tail];
        elements[tail] = null;
        size--;
        return temp;
    }

}
