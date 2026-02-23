package com.assessment.q1.polymorphism;

public class Manager extends Employee{
    double bonus;

    public Manager(int id, String name, double salary, double bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Bonus: "+bonus);
    }
}
