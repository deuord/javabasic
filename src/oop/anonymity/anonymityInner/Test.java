package oop.anonymity.anonymityInner;

import oop.anonymity.Swim;

import static oop.anonymity.Test.goSwimming;

public class Test {
    static void main(String[] args) {
        //匿名内部类的定义格式 = 没有名字的java类+继承/实现+重写方法+创建对象
        //最终格式可以理解为：是一个没有名字的java类对象

        goSwimming(        new Swim(){

            @Override
            public void swim() {
                System.out.println("学生正在游泳");
            }
        });
    }
}
