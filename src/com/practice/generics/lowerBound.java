package com.practice.generics;

import java.util.ArrayList;
import java.util.List;

class AddNumbers{


    public  void addInteger(List<? super Integer> list){

        list.add(10);
        list.add(20);
        list.add(30);


        System.out.println(list);

    }
}




public class lowerBound {
    public static void main(String[] args) {


        AddNumbers addNum = new AddNumbers();

        List<Integer> intList = new ArrayList<>();
        addNum.addInteger(intList);

        List<Number>  numList= new ArrayList<>();
        addNum.addInteger(numList);

        List<Object> objList=new ArrayList<>();
        addNum.addInteger(objList);



    }
}
