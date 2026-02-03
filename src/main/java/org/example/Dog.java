package org.example;

public class Dog extends Animal{
    @Override
    public void speak(){
        System.out.println("Woof");
    }
    public void fetchStick(){
        System.out.println("dog fetched stick");
    }
}
