package com.example;

public class MyHashMap <K,V>{
    private static final int DEFAULT_CAPACITY = 16;
    private Node<K, V>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
       buckets = (Node<K,V>[]) new Node<?,?>[DEFAULT_CAPACITY];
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

    public V put(K key, V value){
        int bucketIndex = getBucketIndex(key);
         Node<K,V> current = buckets[bucketIndex];
        while (current != null) {
            if(current.key.equals(key)){
                V previous = current.value;
                current.value = value;
                return  previous;
            }
            current = current.next;
        }

        Node<K, V> newNode = new Node<>(key, value);
       newNode.next = buckets[bucketIndex];
       buckets[bucketIndex] = newNode;
        size++;
        return null;
    }

    public V get(K key){
       int bucketIndex = getBucketIndex(key);
        Node<K, V> current = buckets[bucketIndex];
        while(current != null){
           if(current.key.equals(key)){
               return current.value;
           }
          current = current.next;
        }
        return null;
    }

    public boolean containsKey(K key){
        int bucketIndex = getBucketIndex(key);
        Node<K, V> current = buckets[bucketIndex];
        while(current != null){
            if(current.key.equals(key)){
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
            if (current.key.equals(key)) {

                if (previous == null) {
                    buckets[bucketIndex] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;

                return current.value;
            }

            previous = current;
            current = current.next;
        }

        return null;
    }

    private int getBucketIndex(K key) {
        return Math.floorMod(key.hashCode(),buckets.length);
    }
}
