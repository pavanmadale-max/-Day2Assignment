package com.practice.generics;

class numberOperator<T extends Number>{

    T value;

    public numberOperator(T value){
        this.value=value;
    }


    public void printDoubleValue(){
        System.out.println(value.doubleValue());
    }
}

public class upperBound {
    public static void main(String[] args) {


        numberOperator<Integer> num = new numberOperator<>(50);
        num.printDoubleValue();

        numberOperator<Double>  num1= new numberOperator<>(10.0);
        num1.printDoubleValue();



    }
}
