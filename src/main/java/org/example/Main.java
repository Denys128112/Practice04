package org.example;

class Main{
    public static void main(String[] args) {
        run();
    }
    public static void run(){
        Animal[] animals={new Dog(),new Cat(),new Cat(),new Dog()};
        for (Animal a: animals){
            a.speak();
            if(a instanceof Dog dog){
                dog.fetchStick();
            }
            //a.fetchStick(); буде ClassCastException
        }
       /* A a=new B();
        a.process("hi");*/
    }
}