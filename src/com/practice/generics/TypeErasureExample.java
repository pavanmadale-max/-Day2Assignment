package com.practice.generics;

import java.util.ArrayList;
import java.util.List;

public class TypeErasureExample {


    public static void main(String[] args) {


        //java removes generic type information at runtime

        List<String> names=new ArrayList<>();
        List<Integer> numbers=new ArrayList<>();

        // At runtime, both are just ArrayList
        System.out.println(names.getClass());
        System.out.println(numbers.getClass());

        // Check if runtime classes are same
        System.out.println(names.getClass()==numbers.getClass());


    }
}
