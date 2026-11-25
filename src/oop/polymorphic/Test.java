package oop.polymorphic;

public class Test {
    public static void main(String[] args){
        Student stu = new Student("123456","zhangsan","张三");

        StudentManager sm = new StudentManager();
        sm.register(stu);

        Teacher t = new Teacher("123456","lisi","李四");
        sm.register(t);
    }
}
