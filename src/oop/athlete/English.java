package oop.athlete;

public interface English {
    default void speak() {
        System.out.println("说英语");
    }
}
