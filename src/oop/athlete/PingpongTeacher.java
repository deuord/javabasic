package oop.athlete;

public class PingpongTeacher extends Teacher implements English{
    @Override
    public void teach(){
        System.out.println("教乒乓球");
    }
}
