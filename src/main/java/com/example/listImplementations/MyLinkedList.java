package com.example.listImplementations;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class MyLinkedList<T> implements Iterable<T>{
    private Node<T> head;
    private Node<T> tail;
    private int size;
    private int modCount;

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {

            private Node<T> current = head;
            private Node<T> lastReturned = null;
            private int expectedModCount = modCount;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                checkForComodification();
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T element = current.element;
                lastReturned = current;
                current = current.next;
                return element;
            }
            @Override
            public void remove() {
                checkForComodification();
                if (lastReturned == null) {
                    throw new IllegalStateException();
                }
                unlink(lastReturned);
                lastReturned = null;
                expectedModCount++;
            }
            private void checkForComodification() {
                if (expectedModCount != modCount) {
                    throw new ConcurrentModificationException();
                }
            }
        };

    }

    private static class Node<T> {
        T element;
        Node<T> next;
        Node<T> prev;

        Node(T element) {
            this.element = element;
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean add(T element) {
        Node<T> newNode = new Node<>(element);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        modCount++;
        size++;

        return true;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node<T> current;
        if (index < size / 2) {
            current = head;
            int currentIndex = 0;
            while (currentIndex != index) {
                current = current.next;
                currentIndex++;
            }
        } else {
            int currentIndex = size - 1;
            current = tail;
            while (currentIndex != index) {
                current = current.prev;
                currentIndex--;
            }
        }
        return current.element;
    }

    private Node<T> node(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        Node<T> current;
        if (index < size / 2) {
            current = head;
            int currentIndex = 0;
            while (currentIndex != index) {
                current = current.next;
                currentIndex++;
            }
        } else {
            int currentIndex = size - 1;
            current = tail;
            while (currentIndex != index) {
                current = current.prev;
                currentIndex--;
            }
        }

        return current;
    }

    public T set(int index, T element) {
        Node<T> current = node(index);

        T previousElement = current.element;

        current.element = element;

        return previousElement;
    }

    public void add(int index, T element) {
        if (index == size) {
            add(element);
            return;
        }

        Node<T> current = node(index);
        Node<T> newNode = new Node<>(element);
        Node<T> previous = current.prev;

        if (index == 0) {
            newNode.next = current;
            current.prev = newNode;
            head = newNode;
        } else {
            newNode.next = current;
            newNode.prev = previous;
            current.prev = newNode;
            previous.next = newNode;
        }
modCount++;

        size++;
    }

    public T remove(int index) {
        return unlink(node(index));
    }

    public int indexOf(Object element) {
        Node<T> current = head;
        int index = 0;
        while (index < size) {
            if (Objects.equals(element, current.element)) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    public int lastIndexOf(Object element) {
        Node<T> current = tail;
        int index = size - 1;
        while (index >= 0) {
            if (Objects.equals(element, current.element)) {
                return index;
            }
            index--;
            current = current.prev;
        }
        return -1;
    }

    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    public boolean remove(Object element) {
       Node<T> current = head;

     while(current != null){
         if(Objects.equals(element,current.element)){
             unlink(current);
             return true;
         }
         current = current.next;
     }
        return false;
    }
    private T unlink(Node<T> current) {
        Node<T> previous = current.prev;
        Node<T> next = current.next;
        T removedElement = current.element;
        if (previous == null) {
            head = next;
        } else {
            previous.next = next;
        }
        if (next == null) {
            tail = previous;
        } else {
            next.prev = previous;
        }
        current.element = null;
        current.next = null;
        current.prev = null;
        size--;
        modCount++;
        return removedElement;
    }
    public void clear() {
        Node<T> current = head;

        while (current != null) {
            Node<T> next = current.next;

            current.element = null;
            current.next = null;
            current.prev = null;

            current = next;
            modCount++;
        }

        head = null;
        tail = null;
        size = 0;
    }
    public void addFirst(T element) {
        add(0,element);
    }
    public void addLast(T element) {
        add(element);
    }
    public T getFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
      return get(0);
    }

    public T getLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
      return get(size-1);
    }
    public T removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return unlink(head);
    }

    public T removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return unlink(tail);
    }
    public T peekFirst() {
        return isEmpty() ? null : head.element;
    }

    public T peekLast() {
        return isEmpty() ? null : tail.element;
    }
    public T pollFirst() {
        return isEmpty() ? null : unlink(head);
    }

    public T pollLast() {
        return isEmpty() ? null : unlink(tail);
    }
    public boolean offerFirst(T element) {
        add(0,element);
        return true;
    }

    public boolean offerLast(T element) {
       add(element);
       return true;
    }
    public boolean offer(T element) {
       add(element);
       return true;
    }

    public T poll() {
        return isEmpty() ? null : unlink(head);
    }

    public T remove() {
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        return unlink(head);
    }

    public T peek() {
        return peekFirst();
    }

    public T element() {
        return getFirst();
    }
    public void push(T element) {
        addFirst(element);
    }

    public T pop() {
        return removeFirst();
    }

}
