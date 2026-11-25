package oop.interfaces;

public class GuaGua extends Animal implements Swim {
    public GuaGua(String color, String name) {
        super(color, name);
    }

    public GuaGua() {
    }

    @Override
    public void eat() {
        System.out.println("吃虫子");
    }

    @Override
    public void swim() {
        System.out.println("青蛙是蛙泳");
    }
}
