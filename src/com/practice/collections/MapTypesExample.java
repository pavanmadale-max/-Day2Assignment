package com.practice.collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.Map;

public class MapTypesExample {

    public static void main(String[] args) {

        // HashMap → No order
        Map<Integer, String> hashMapEx = new HashMap<>();
        hashMapEx.put(3, "Apple");
        hashMapEx.put(1, "Banana");
        hashMapEx.put(2, "Cherry");

        System.out.println("HashMap (No Order):");
        System.out.println(hashMapEx);


        // LinkedHashMap → Insertion order
        Map<Integer, String> linkedMapEx = new LinkedHashMap<>();
        linkedMapEx.put(3, "Apple");
        linkedMapEx.put(1, "Banana");
        linkedMapEx.put(2, "Cherry");

        System.out.println("\nLinkedHashMap (Insertion Order):");
        System.out.println(linkedMapEx);


        // TreeMap → Sorted by key
        Map<Integer, String> treeMapEx = new TreeMap<>();
        treeMapEx.put(3, "Apple");
        treeMapEx.put(1, "Banana");
        treeMapEx.put(2, "Cherry");

        System.out.println("\nTreeMap (Sorted Order):");
        System.out.println(treeMapEx);
    }
}

