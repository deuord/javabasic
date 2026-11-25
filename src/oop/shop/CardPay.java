package oop.shop;

/**
 * 银行卡支付：第三个实现
 *
 * 它和 WechatPay/AlipayPay 毫无血缘关系（不是继承同一个父类），
 * 但因为都 implements PayChannel，所以能塞进同一个数组、被同一段代码调用。
 *
 * 这叫"面向接口编程"：代码依赖的是 PayChannel 这个约定，
 * 而不是 WechatPay 这个具体类。以后新增"云闪付"，不用改任何老代码。
 */
public class CardPay implements PayChannel {

    @Override
    public String getName() {
        return "银行卡";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("    [银行卡] 走银联通道，扣款 " + amount + " 元");
        return true;                // 银行卡不限额
    }
}
