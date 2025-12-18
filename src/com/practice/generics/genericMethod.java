package com.practice.generics;

class Print{

    public <T> void print(T value){

        System.out.println(value);
    }
}


public class genericMethod {

    public static void main(String[] args) {
        Print p=new Print();
        p.print("Pavan");
        p.print(100);
        p.print(30.0);
    }
}
