package oop.animal;

public abstract class Animal {
    private String name;
    private String color;

    public Animal(String color, String name) {
        this.color = color;
        this.name = name;
    }

    public Animal() {
    }


    public abstract void eat();

    public void drink(){
        System.out.println("喝水");
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
