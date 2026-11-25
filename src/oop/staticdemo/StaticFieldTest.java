package oop.staticdemo;

public class StaticFieldTest {
    public static void main(String[] args){
        Student.teacherName = "小雯老师";
        Student stu1 = new Student();
        Student stu2 = new Student();
        stu1.name = "小诗诗";
        stu1.age = 19;
        stu1.show();
        stu2.show();
    }
}
