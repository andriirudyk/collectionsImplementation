package com.example.setImplementations;

import com.example.mapImplementations.MyHashMap;

import java.util.Iterator;
import java.util.Objects;

public class MyHashSet<T> implements Iterable<T>{

    private static final Object PRESENT = new Object();

    private final MyHashMap<T, Object> map;

    public MyHashSet() {
        map = new MyHashMap<>();
    }

    public int size() {
       return map.size();
    }

    public boolean isEmpty() {
       return map.size() == 0;
    }
    public boolean add(T element){
        return map.put(element, PRESENT) == null;
    }
    public boolean contains(Object element){
        return map.containsKey(element);
    }
    public boolean remove(T element){
        return map.remove(element) == PRESENT;
    }
    public void clear(){
        map.clear();
    }

    @Override
    public Iterator<T> iterator() {
        return map.keyIterator();
    }
    public boolean addAll(Iterable<? extends T> elements) {
        boolean modified = false;

        for(T element : elements){
            if(add(element)){
                modified = true;
            }
        }

        return modified;
    }
    public boolean containsAll(Iterable<? extends T> elements) {
        for(T element : elements){
            if(!contains(element)){
                return false;
            }
        }
        return true;
    }
    public boolean removeAll(Iterable<? extends T> elements) {
        if (elements == this) {
            boolean modified = !isEmpty();
            if(modified){
                clear();
            }
        return modified;
        }
        boolean modified = false;

        for (T element : elements) {
            if (remove(element)) {
                modified = true;
            }
        }

        return modified;
    }
    public boolean retainAll(Iterable<? extends T> elements) {
        boolean modified = false;

        MyHashSet<T> elementsToKeep = new MyHashSet<>();
        elementsToKeep.addAll(elements);

        Iterator<T> iterator = iterator();

       while(iterator.hasNext()){
           T element = iterator.next();
           if(!elementsToKeep.contains(element)){
               iterator.remove();
               modified = true;
           }
       }

        return modified;
    }
    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if (!(obj instanceof MyHashSet<?>)) {
            return false;
        }
        MyHashSet<?> other = (MyHashSet<?>) obj;
        if (this.size() != other.size()) {
            return false;
        }
        for(T element : this){
            if(!other.contains(element)){
                return false;
            }
        }
        return true;
    }
    @Override
    public int hashCode() {
        int hash = 0;

        for(T element : this){
            hash += Objects.hashCode(element);
        }


        return hash;
    }
}
