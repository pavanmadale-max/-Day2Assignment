package com.practice.generics;

interface calculator<T>{

    public void add(T a,T b);

}
class integerCalculator implements  calculator<Integer>{

public void add(Integer a,Integer b){
    System.out.println(a+b);
}
}


public class genericInterface {

    public static void main(String[] args) {
        calculator<Integer> cal=new integerCalculator();
        cal.add(10,20);
    }
}

