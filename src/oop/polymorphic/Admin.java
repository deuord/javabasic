package oop.polymorphic;

public class Admin extends Person{
    public Admin(String password, String username, String name) {
        super(password, username, name);
    }

    public Admin() {
    }


    public void work(){
        System.out.println("管理员的工作是管理网站");
    }
}
