package com.practice.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

class Iterpatorpattern {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();
        names.add("A");
        names.add("B");
        names.add("C");

        // 1. For-Each Loop
        System.out.println("For-Each Loop:");
        for (String n : names) {
            System.out.println(n);
        }

        // 2. Iterator (forward only)
        System.out.println("\nIterator:");
        Iterator<String> it = names.iterator();
        while (it.hasNext()) {
            String value = it.next();
            System.out.println(value);
        }

        // 3. ListIterator (forward + backward)
        System.out.println("\nListIterator Forward:");
        ListIterator<String> li = names.listIterator();
        while (li.hasNext()) {
            System.out.println(li.next());
        }

        System.out.println("\nListIterator Backward:");
        while (li.hasPrevious()) {
            System.out.println(li.previous());
        }
    }
}
