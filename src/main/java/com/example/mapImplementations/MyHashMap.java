package com.example.mapImplementations;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class MyHashMap<K, V> {
    private static final int DEFAULT_CAPACITY = 16;
    private Node<K, V>[] buckets;
    private int size;
    private static final double LOAD_FACTOR = 0.75;
    private int modCount;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        buckets = (Node<K, V>[]) new Node<?, ?>[DEFAULT_CAPACITY];
    }

    private static class Node<K, V> {
        private final K key;
        private V value;
        private Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
        }

    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public V put(K key, V value) {
        int bucketIndex = getBucketIndex(key);
        Node<K, V> current = buckets[bucketIndex];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                V previous = current.value;
                current.value = value;
                return previous;
            }
            current = current.next;
        }

        Node<K, V> newNode = new Node<>(key, value);
        newNode.next = buckets[bucketIndex];
        buckets[bucketIndex] = newNode;
        size++;
        modCount++;
        if (size > buckets.length * LOAD_FACTOR) {
            resize();
        }
        return null;
    }

    public V get(K key) {
        int bucketIndex = getBucketIndex(key);
        Node<K, V> current = buckets[bucketIndex];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(Object key) {
        int bucketIndex = getBucketIndex(key);
        Node<K, V> current = buckets[bucketIndex];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public V remove(K key) {
        int bucketIndex = getBucketIndex(key);
        Node<K, V> current = buckets[bucketIndex];
        Node<K, V> previous = null;
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                if (previous == null) {
                    buckets[bucketIndex] = current.next;
                } else {
                    previous.next = current.next;
                }
                modCount++;
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }

        return null;
    }

    private int getBucketIndex(Object key) {
        if (key == null) {
            return 0;
        }
        return Math.floorMod(key.hashCode(), buckets.length);
    }

    public int capacity() {
        return buckets.length;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] oldBucket = buckets;
        buckets = (Node<K, V>[]) new Node<?, ?>[oldBucket.length * 2];
        for (int i = 0; i < oldBucket.length; i++) {
            Node<K, V> current = oldBucket[i];
            while (current != null) {
                Node<K, V> next = current.next;

                int newBucketIndex = getBucketIndex(current.key);

                current.next = buckets[newBucketIndex];
                buckets[newBucketIndex] = current;

                current = next;
            }
        }
    }

    public void clear() {
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = null;
        }
        size = 0;
        modCount++;
    }

    public Iterator<K> keyIterator() {
        return new Iterator<K>() {
            private Node<K, V> lastReturned = null;
            private int bucketIndex = 0;
            private Node<K, V> current;
            private int expectedModCount = modCount;

            {
                advanceToNextBucket();
            }

            private void advanceToNextBucket() {
                while (current == null && bucketIndex < buckets.length) {
                    current = buckets[bucketIndex++];
                }
            }
            private void checkForComodification() {
                if (expectedModCount != modCount) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public K next() {
                checkForComodification();
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                lastReturned = current;
                K key = current.key;

                current = current.next;

                advanceToNextBucket();
                return key;
            }

            @Override
            public void remove() {
               if(lastReturned == null){
                   throw new IllegalStateException();
               }
              checkForComodification();
               MyHashMap.this.remove(lastReturned.key);
               lastReturned = null;
               expectedModCount = modCount;
            }
        };
    }
}
