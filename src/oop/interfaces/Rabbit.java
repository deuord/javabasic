package oop.interfaces;

public class Rabbit extends Animal{

    public Rabbit(String color, String name) {
        super(color, name);
    }

    public Rabbit() {
    }

    @Override
    public void eat(){
        System.out.println("兔子吃胡萝卜");
    }
}
