package com.practice.generics;

import java.util.ArrayList;
import java.util.List;

public class wildcards {

    //unbounded wildcard <?>
   // Can read, type doesn't matter
    public void printAnything(List<?> list){
        for(Object item:list){
            System.out.print(item+" ");
        }
    }

    // ? extends T (Upper Bounded Wildcard)
    //any type that is T or a subclass of T
    public void printNumber(List<? extends Number> num){
        for(Number x:num){
            System.out.println(x);
        }
    }

    //? super T (lower bounded wildcard)
    //any type that is T or parentclass of T
   // Can add Integer (Consumer)
    // Read returns Object

    public void addNumber(List<? super Integer> lst){
        lst.add(10);
        lst.add(20);
        lst.add(30);
        lst.add(40);
   for(Object num: lst) {
       System.out.println(num);
   }
    }

}

class wildcardMian{
    public static void main(String[] args) {

        wildcards w=new wildcards();

        List<Integer> a=List.of(1,2,3);
        List<String> b=List.of("A","B","C");
        List<Double> c=List.of(1.0,2.0,3.0);

        //unbound wildcard
        w.printAnything(a);
        w.printAnything(b);
        w.printAnything(c);

        //UpperBounded wildcard
        w.printNumber(a);


        List<Number> lst=new ArrayList<>();


        //LowerBounded wildcard
        w.addNumber(lst);



    }
}
