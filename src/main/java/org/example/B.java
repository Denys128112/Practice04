package org.example;

public class B extends A{
    @Override
    public void process(Object o) {
        System.out.println("B:Object");
    }

    public void process(String s) {
        System.out.println("B:String");
    }
}
