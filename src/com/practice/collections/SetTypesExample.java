package com.practice.collections;


import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import java.util.Set;

public class SetTypesExample {

    public static void main(String[] args) {

        // HashSet → No order
        Set<String> hashSetEx = new HashSet<>();
        hashSetEx.add("Banana");
        hashSetEx.add("Apple");
        hashSetEx.add("Cherry");

        System.out.println("HashSet (No Order):");
        System.out.println(hashSetEx);


        // LinkedHashSet → Insertion order
        Set<String> linkedSetEx = new LinkedHashSet<>();
        linkedSetEx.add("Banana");
        linkedSetEx.add("Apple");
        linkedSetEx.add("Cherry");

        System.out.println("\nLinkedHashSet (Insertion Order):");
        System.out.println(linkedSetEx);


        // TreeSet → Sorted Order
        Set<String> treeSetEx = new TreeSet<>();
        treeSetEx.add("Banana");
        treeSetEx.add("Apple");
        treeSetEx.add("Cherry");

        System.out.println("\nTreeSet (Sorted Order):");
        System.out.println(treeSetEx);
    }
}
