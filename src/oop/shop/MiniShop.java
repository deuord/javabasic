package oop.shop;

/**
 * 一个小型收银系统 —— 抽象类 + 接口 + 多态 + 组合
 *
 * 这个包回答你那个问题："学这些将来写代码到底有没有用。"
 *
 * 答案是：这一章的每一个语法点，都是为了让 Order 那个类能够
 * **不认识任何具体实现**，却能把它们全部跑起来。
 *
 * 运行：
 *   java -cp out oop.shop.MiniShop
 * 或 IDEA 里点 main 左边的绿三角。
 */
public class MiniShop {

    public static void main(String[] args) {

        // 基础订单：三件商品，共 320 元
        Order order = new Order("NO202611250001")
                .add("机械键盘", 299)
                .add("鼠标垫", 21);

        // ═══ 1. 接口的价值：三个毫无血缘关系的类，用一段代码全部跑通 ═══
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║  1. 同一个订单，换三种支付方式            ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // 声明成接口类型，装不同实现
        PayChannel[] channels = { new WechatPay(), new AlipayPay(), new CardPay() };
        for (PayChannel channel : channels) {
            order.checkout(new NoDiscount(), channel);
        }

        // ═══ 2. 抽象类的价值：父类定好骨架，子类只填算法 ═══
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║  2. 同一个订单，换四种优惠策略            ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // 注意 describe() 是抽象类里写好的一行代码，子类没有重写它，
        // 但它内部调用的 calculate() 会落到各个子类的实现上 —— 这就是多态。
        Discount[] discounts = {
                new NoDiscount(),
                new FullReduction(300, 50),
                new PercentOff(0.8),
                new FullReduction(500, 100)     // 门槛没到，不优惠
        };
        for (Discount d : discounts) {
            d.describe(320);
        }

        // ═══ 3. 组合：优惠 + 支付随意搭配 ═══
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║  3. 优惠 + 支付自由组合                   ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // 4 种优惠 × 3 种支付 = 12 种组合，Order 一行都不用改
        System.out.println("  （下面演示 2 种组合，其余同理）");
        order.checkout(new PercentOff(0.8), new AlipayPay());
        order.checkout(new FullReduction(300, 50), new CardPay());

        // ═══ 4. 超限额的失败路径 ═══
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║  4. 支付失败的情况（微信限额 5000）       ║");
        System.out.println("╚══════════════════════════════════════════╝");
        Order big = new Order("NO202611250002").add("整台电脑", 8999);
        big.checkout(new NoDiscount(), new WechatPay());   // 失败
        big.checkout(new NoDiscount(), new AlipayPay());   // 成功

        System.out.println("\n══════════════════════════════════════════");
        System.out.println("Order 类里没有出现任何一个具体类名。");
        System.out.println("新增一种支付方式 = 新写一个 class implements PayChannel");
        System.out.println("新增一种优惠   = 新写一个 class extends Discount");
        System.out.println("Order 永远不用改 —— 这就是这一章的实际用途。");
    }
}
