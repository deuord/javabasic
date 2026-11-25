package oop.override;

public class ThirdGenerationPhone extends SecondGenerationPhone {

    @Override //这个重写的方法注释是给虚拟机看的
    public void call() {
        super.call();
    }

    public  void playGame(){
        System.out.println("玩游戏");
    }
}
