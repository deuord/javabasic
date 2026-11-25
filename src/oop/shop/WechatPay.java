package oop.shop;

/**
 * 微信支付：PayChannel 的一个实现
 *
 * 注意 implements 关键字，以及方法上的 @Override：
 * @Override 在实现接口方法时也能用，作用是让编译器帮你检查
 * "这个方法真的是在实现接口里的方法吗"，写错名字会直接报错。
 */
public class WechatPay implements PayChannel {

    @Override
    public String getName() {
        return "微信支付";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("    [微信] 拉起二维码，收款 " + amount + " 元");
        return amount <= 5000;      // 假装微信限额 5000
    }
}
