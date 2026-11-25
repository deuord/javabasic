package oop.polymorphic;

public class Person {
    private String name;  //名字
    private String username;  //账号
    private String password; //密码

    public void work(){
        System.out.println("工作");
    }

    public Person(){
    }


    public Person(String password, String username, String name) {
        this.password = password;
        this.username = username;
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
