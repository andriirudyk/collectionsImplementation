package com.example.listImplementations;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class MyArrayList<T> implements Iterable<T> {
    private final static int DEFAULT_CAPACITY = 16;
    private Object[] elements;
    private int size;

    public MyArrayList() {
        elements = new Object[DEFAULT_CAPACITY];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean add(T element) {
        if (size == elements.length) {
            resize();
        }
        elements[size] = element;
        size++;

        return true;
    }

    public void add(int index, T element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        if (size == elements.length) {
            resize();
        }

        for (int i = size - 1; i >= index; i--) {
            elements[i + 1] = elements[i];
        }
        elements[index] = element;
        size++;
    }

    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        T temp = (T) elements[index];

        for (int i = index + 1; i < size; i++) {
            elements[i - 1] = elements[i];
        }

        elements[size - 1] = null;

        size--;
        return temp;
    }
    public boolean remove(Object element) {
        int index = indexOf(element);

        if (index == -1) {
            return false;
        }

        remove(index);
        return true;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return (T) elements[index];
    }

    private void resize() {
        Object[] newArray = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            newArray[i] = elements[i];
        }
        elements = newArray;
    }

    public T set(int index, T element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        T temp = (T) elements[index];
        elements[index] = element;
        return temp;
    }
    public int indexOf(Object element) {
       for(int i = 0;i<size;i++){
           if(Objects.equals(element, elements[i])){
               return i;
           }
       }
       return -1;
    }
    public int lastIndexOf(Object element) {

        for(int i = size-1;i>=0;i--){
            if(Objects.equals(element,elements[i])){
                return i;
            }
        }
        return -1;
    }

    public boolean contains(Object element) {
    return indexOf(element)!=-1;
    }
    public void clear(){
       for(int i = 0; i<size;i++){
           elements[i] = null;
       }
        size = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {

            private int cursor = 0;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @Override
            public T next() {
                if(!hasNext()){
                    throw new NoSuchElementException();
                }
                return (T) elements[cursor++];
            }
        };
    }
}
