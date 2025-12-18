package com.practice.generics;

class Box<T>{
    T value;

    public Box(T value){

        this.value=value;
    }
}
public class singleType {
    public static void main(String[] args) {
        //decide the type while creating object.
        Box<String> b1=new Box<>("Pavan");
        System.out.println(b1.value);

        Box<Integer> b2=new Box<>(30);
        System.out.println(b2.value);
    }
}
