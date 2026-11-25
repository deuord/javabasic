package oop.staticdemo;

public class Student {
    String name;
    int age;
    static String teacherName;

    public void show() {
        System.out.println(name + "," +age + "," + teacherName);
    }
}
