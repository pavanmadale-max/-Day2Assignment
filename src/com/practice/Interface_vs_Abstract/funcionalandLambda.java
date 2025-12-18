package com.practice.Interface_vs_Abstract;

public interface funcionalandLambda {

    void greet();
}

class demoLambdaExpression{
    public static void main(String[] args) {
        funcionalandLambda g=()->System.out.println("hello , welcome");

        g.greet();
    }
}
