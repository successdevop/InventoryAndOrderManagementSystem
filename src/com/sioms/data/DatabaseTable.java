package com.sioms.data;

import java.util.concurrent.ConcurrentHashMap;


public class DatabaseTable<K, V>{
    private final ConcurrentHashMap<K, V> objectsStorage = new ConcurrentHashMap<>();

    public ConcurrentHashMap<K, V> getObjectStorage(){
        return this.objectsStorage;
    }
}