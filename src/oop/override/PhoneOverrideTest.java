package oop.override;

public class PhoneOverrideTest {

    public static void main(String[] args){
        //第一代手机：
        //打电话
        FirstGenerationPhone phone1 = new FirstGenerationPhone();
        phone1.call();
        //第二代手机：
        //打电话发短信
        SecondGenerationPhone phone2 = new SecondGenerationPhone();
        phone2.call();
        phone2.message();
        //第三代手机
        //打电话升级为视频通话，发短信，玩游戏
        ThirdGenerationPhone phone3 = new ThirdGenerationPhone();
        phone3.call();
        phone3.message();
        phone3.playGame();
    }
}
