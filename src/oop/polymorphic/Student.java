package oop.polymorphic;

public class Student extends Person{
    public Student(String password, String username, String name) {
        super(password, username, name);
    }

    public Student() {
    }

    @Override
    public void work(){
        System.out.println("学生的工作是学习");
    }
}
