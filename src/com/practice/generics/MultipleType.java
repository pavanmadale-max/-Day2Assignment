package com.practice.generics;

class Pairs<K,V>{
    K key;
    V value;
    public Pairs(K key,V value){
        this.key=key;
        this.value=value;
    }
}


public class MultipleType {

    public static void main(String[] args) {
        Pairs<Integer,String> p1=new Pairs<>(1,"Pavan");
        System.out.println(p1.key+" "+p1.value);

        Pairs<Float,String> p2=new Pairs<>(1.0f,"Pavan");
        System.out.println(p2.key+" "+p2.value);
    }
}


