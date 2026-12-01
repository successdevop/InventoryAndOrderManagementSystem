package com.sioms.data;

import java.util.concurrent.ConcurrentHashMap;

public class DatabaseTables<K, V>{
    private final ConcurrentHashMap<K, V> objectsStorage = new ConcurrentHashMap<>();

    public ConcurrentHashMap<K, V> getStorage(){
        return this.objectsStorage;
    }
}