package com.practice.Interface_vs_Abstract;

interface delivery {

    void delivery();

    default void showStatus(){
        System.out.println("delivery is being processed.");
    }
}

class flipkartDelivery implements delivery {
    public void delivery(){
        System.out.println("delivered by flipkart delivery service.");
    }
}

class amazonDelivery implements delivery {
    public void  delivery(){
        System.out.println("delivered by amazon delivery service.");
    }
}

class Main{
    public static void main(String[] args) {
        delivery d1=new flipkartDelivery();
        d1.delivery();
        d1.showStatus();
        delivery d2=new amazonDelivery();
        d2.delivery();
        d2.showStatus();
    }
}

