package oop.animal;

public class Test {
    public static void main(String[] args){
        //创建猫类的对象
        Cat c = new Cat("咪咪","白色");
        System.out.println(c.getName()+","+c.getColor());
        c.eat();
        c.catchMouse();
        c.drink();
    }
}
