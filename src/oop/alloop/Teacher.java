package oop.alloop;

public class Teacher extends Person{
    private String grade;

    public Teacher() {
    }

    public void teach(){
        System.out.println("教书");
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
