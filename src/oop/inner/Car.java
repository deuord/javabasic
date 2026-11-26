package oop.inner;

public class Car {
    //年龄、颜色、发动机的品牌
    String carBrand;
    int carAge;
    String carColor;

    //发动机的品牌、使用年限
    private class Engine{
        String engineBrand; //发动机品牌
        int engineAge;  //发动机使用年限
    }
}
