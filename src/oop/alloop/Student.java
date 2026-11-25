package oop.alloop;

public class Student extends Person{
    private String grade;

    public Student() {
    }

    public void study(){
        System.out.println("学习");
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
