package oop.shop;

/**
 * 支付渠道（接口）
 *
 * 这就是你以后在 Spring 里天天见到的东西：
 *   public interface UserService { ... }
 *   public class UserServiceImpl implements UserService { ... }
 *
 * 接口只规定"有哪些能力"，不管"怎么实现"。
 * 谁 implements 它，谁就必须把这几个方法写出来。
 *
 * Go 对照：
 *   type PayChannel interface {
 *       Name() string
 *       Pay(amount float64) bool
 *   }
 * Go 是"你有这几个方法就自动算满足"（隐式）；
 * Java 必须写 implements（显式）。
 */
public interface PayChannel {

    /** 渠道名字，用于打印 */
    String getName();

    /**
     * 执行支付。
     * @param amount 金额（元）
     * @return 是否支付成功
     */
    boolean pay(double amount);
}
