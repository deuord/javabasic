package oop.interfaces;

public class Dog extends Animal implements Swim{

    public Dog() {
    }

    @Override
    public void eat() {
        System.out.println("狗吃骨头");
    }

    public Dog(String color, String name) {
        super(color, name);
    }

    @Override
    public void swim() {
        System.out.println("狗会狗刨式游泳");
    }
}
