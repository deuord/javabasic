package oop.interfaces;

public class Test {
    static void main(String[] args) {
        GuaGua g = new GuaGua("青蛙","绿色");
        g.eat();
        g.swim();
        Dog d = new Dog("小狗","黄色");
        d.eat();
        d.swim();
        Rabbit r = new Rabbit("小兔","fense");
        r.eat();
    }
}
