package com.practice.Interface_vs_Abstract;

abstract class employee{
    String name;

    public employee(String name){
        this.name=name;
    }

    public abstract double calculateSalary();

    public void show(){
        System.out.println(name);
    }

}
class fullTimeEmployee extends employee{

    public fullTimeEmployee(String name){
        super(name);
    }
    public double calculateSalary(){

        return 5000;
    }
}

public class DemoAbstract {
    public static void main(String[] args) {


        employee emp = new fullTimeEmployee("Pavan");
        emp.show();
        System.out.println(emp.calculateSalary());

    }
}
