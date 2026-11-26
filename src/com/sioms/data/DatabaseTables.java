package com.sioms.data;

import java.util.concurrent.ConcurrentHashMap;

public class DatabaseTables<K, V>{
    private final ConcurrentHashMap<K, V> objects = new ConcurrentHashMap<>();
}