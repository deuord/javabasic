package oop.shop;

/**
 * 无优惠（占位实现）
 *
 * 这是一个很实用的技巧：与其到处写 if (discount != null)，
 * 不如给一个"什么都不做"的实现，让调用方永远不用判空。
 * 这叫**空对象模式**（Null Object Pattern），你在 Spring 里会经常见到。
 */
public class NoDiscount extends Discount {

    public NoDiscount() {
        super("无优惠");
    }

    @Override
    public double calculate(double original) {
        return original;
    }
}
