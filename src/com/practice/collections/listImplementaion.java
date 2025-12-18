package com.practice.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class listImplementaion {
    public static void main(String[] args) {

        // ArrayList example
        List<String> arrayList = new ArrayList<>();
        arrayList.add("A");
        arrayList.add("B");
        arrayList.add("C");
        System.out.println("ArrayList: " + arrayList);
        System.out.println("ArrayList get(1): " + arrayList.get(1)); // Fast

        // LinkedList example
        List<String> linkedList = new LinkedList<>();
        linkedList.add("A");
        linkedList.add("B");
        linkedList.add("C");
        linkedList.add(1, "X"); // Fast insert in middle
        System.out.println("LinkedList: " + linkedList);

        // Slow random access example:
        System.out.println("LinkedList get(2): " + linkedList.get(2)); // Slow

    }
    }
