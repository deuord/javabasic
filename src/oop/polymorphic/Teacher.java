package oop.polymorphic;

public class Teacher extends  Person{

    public Teacher(String password, String username, String name) {
        super(password, username, name);
    }

    public Teacher() {
    }

    @Override
    public void work(){
        System.out.println("老师的工作1时教书");
    }
}
