package oop.shop;

import java.util.ArrayList;
import java.util.List;

/**
 * 订单：把"优惠"和"支付"两个扩展点组装起来
 *
 * 注意这个类里**一次都没有出现** WechatPay、PercentOff 这些具体类名。
 * 它只认识两个抽象：Discount（怎么算钱）和 PayChannel（怎么收钱）。
 *
 * 这就是"面向接口编程"的实际含义：
 *   以后加"云闪付"、加"第二件半价"，**这个类一个字都不用改**。
 *
 * 你在公司里写业务代码时，绝大多数类都长这个样子。
 */
public class Order {

    private final String orderNo;
    private final List<String> items = new ArrayList<>();
    private double total;

    public Order(String orderNo) {
        this.orderNo = orderNo;
    }

    /** 加一个商品，返回 this 方便链式调用 */
    public Order add(String item, double price) {
        items.add(item + "（" + price + "元）");
        total += price;
        return this;
    }

    /**
     * 结账：先算优惠，再走支付。
     *
     * 参数类型是抽象类型，所以任何 Discount 子类、任何 PayChannel 实现都能传进来。
     */
    public boolean checkout(Discount discount, PayChannel channel) {
        System.out.println("\n订单号：" + orderNo);
        System.out.println("  商品：" + String.join("、", items));
        System.out.printf("  原价：%.2f 元%n", total);

        double payable = discount.calculate(total);      // 多态：具体算法由子类决定
        System.out.printf("  优惠：%s，应付 %.2f 元%n", discount.name, payable);

        System.out.println("  支付方式：" + channel.getName());
        boolean ok = channel.pay(payable);               // 多态：具体渠道由实现类决定

        System.out.println(ok ? "  ✓ 支付成功" : "  ✗ 支付失败（可能超限额）");
        return ok;
    }
}
