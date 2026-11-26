package oop.anonymity;

public class Test {
    public static void main(String[] args) {
        //要求：在测试类中调用下面的goSwimming方法
        //
        Student s = new Student();
        goSwimming(s);
    }

    //
    public static void goSwimming(Swim s){
        s.swim();
    }
}
