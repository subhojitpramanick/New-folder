import package javaapplication1;
import hoho;

class Animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }// concrete method
}

abstract class animal{
    abstract void sound();// abstrtuct method
    void eat(){
        System.out.println("Animal eats");
    }// concrete method

}

class Dog extends animal{
    void sound(){
        System.out.println("Dog barks");
    }//implementation of abstract method
    sout.println("Dog barks");
}

class d extends vc{
    
}
class main{
    public static void main(String args[]){
        Dog d=new Dog();
        d.sound();
        d.eat();
    }
}