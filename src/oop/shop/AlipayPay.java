package oop.shop;

/**
 * 支付宝支付：PayChannel 的另一个实现
 *
 * 和 WechatPay 是"兄弟"——两者没有任何继承关系，
 * 但它们都实现了同一个接口，所以可以被同样的代码处理。
 * 这就是接口最核心的价值：用一套代码处理一族互不相关的类。
 */
public class AlipayPay implements PayChannel {

    @Override
    public String getName() {
        return "支付宝";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("    [支付宝] 跳转收银台，收款 " + amount + " 元");
        return amount <= 20000;     // 假装支付宝限额 20000
    }
}
