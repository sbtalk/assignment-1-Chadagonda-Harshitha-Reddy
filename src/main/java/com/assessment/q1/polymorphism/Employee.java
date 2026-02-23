package com.assessment.q1.polymorphism;

public class Employee {
    private int id;
    private String name;
    private double salary;
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
void display(){
    System.out.println("Id: "+id);
    System.out.println("Name:"+name);
    System.out.println("Salary: "+salary);
}

}
