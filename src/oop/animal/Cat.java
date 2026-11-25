package oop.animal;

public   class Cat extends Animal {
    public Cat() {
    }

    public Cat(String color, String name) {
        super(color, name);
    }

    @Override
    public void eat() {
        System.out.println("猫吃鱼");
    }

    public void catchMouse(){
        System.out.println("猫抓老鼠");
    }
}
