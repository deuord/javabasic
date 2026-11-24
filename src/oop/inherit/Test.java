package oop.inherit;

/**
 * 继承练习的测试入口
 *
 * 对应：黑马 P104–P113「继承」
 *
 * 这个类不写 extends，它只是"使用"那套继承体系的地方。演示 5 件事：
 *   1. 子类能调用父类、祖父类的方法（telephone/message 来自 Phone，setBrand 来自 IntelligentDevice）
 *   2. 子类自己的方法保留（nfc、coding）
 *   3. 空子类 Ios 只继承不加东西，照样能用
 *   4. 每个对象的数据互相独立（改了 Android 不影响 Ios）
 *   5. instanceof 沿继承链向上判断全为 true
 *
 * 运行：IDEA 里点 main 左边的绿色三角，或命令行
 *   java -cp out oop.inherit.Test
 */
public class Test {

    public static void main(String[] args) {

        // ── 1. Android：三层继承，方法来自三个地方 ──────────────────
        System.out.println("═══ 1. Android（Android → Phone → IntelligentDevice）═══");
        Android android = new Android();
        android.setBrand("华为");        // 祖父类 IntelligentDevice 的方法
        android.setPrice(3999);
        android.telephone();             // 父类 Phone 的方法
        android.message();               // 父类 Phone 的方法
        android.nfc();                   // Android 自己的方法
        show(android);                   // 复用本类的辅助方法

        // ── 2. Ios：空子类，光继承不加东西 ───────────────────────────
        System.out.println("\n═══ 2. Ios（class Ios extends Phone {} 空类）═══");
        Ios ios = new Ios();
        ios.setBrand("苹果");
        ios.setPrice(5999);
        ios.telephone();
        show(ios);

        // ── 3. Computer：另一条分支 ─────────────────────────────────
        System.out.println("\n═══ 3. Computer（Computer → IntelligentDevice）═══");
        Computer computer = new Computer();
        computer.setBrand("MacBook");
        computer.setPrice(12999);
        computer.coding();               // Computer 自己的方法
        show(computer);

        // computer.telephone();   // ← 这行会编译报错：找不到符号
        //                            Computer 和 Phone 是兄弟，不是父子，继承不到

        // ── 4. 每个对象的数据互相独立 ────────────────────────────────
        System.out.println("\n═══ 4. 各对象数据独立（改一个不影响另一个）═══");
        System.out.println("android  的品牌 = " + android.getBrand());
        System.out.println("ios      的品牌 = " + ios.getBrand());
        System.out.println("computer 的品牌 = " + computer.getBrand());

        // ── 5. instanceof：沿继承链向上判断 ──────────────────────────
        System.out.println("\n═══ 5. instanceof 判断（沿继承链向上全为 true）═══");
        System.out.println("android instanceof Android           = " + (android instanceof Android));
        System.out.println("android instanceof Phone             = " + (android instanceof Phone));
        System.out.println("android instanceof IntelligentDevice = " + (android instanceof IntelligentDevice));
        System.out.println("ios     instanceof Phone             = " + (ios instanceof Phone));
        System.out.println("computer instanceof IntelligentDevice = " + (computer instanceof IntelligentDevice));

        // 兄弟之间判断 instanceof 会直接编译报错（编译器能确定不可能成立）：
        //   android instanceof Computer
        //   → 错误: 不兼容的类型: Android无法转换为Computer
        // 这条错误本身就是证明：Computer 和 Android 没有继承关系。

        // ── 6. 父类引用指向子类对象（P114 多态的预告）─────────────────
        System.out.println("\n═══ 6. 父类引用指向子类对象（多态预告）═══");
        IntelligentDevice device = new Android();   // 父类型的变量，装子类的对象
        device.setBrand("小米");                     // 只能调用父类声明过的方法
        System.out.println("通过父类引用拿到的品牌 = " + device.getBrand());

        // device.nfc();   // ← 编译报错：变量类型是 IntelligentDevice，它没有 nfc()
        //                    想看 nfc 必须强制类型转换：
        ((Android) device).nfc();                   // 强转之后就能调了
    }

    /**
     * 辅助方法：打印一个智能设备的信息。
     * 关键点：参数类型写成最上层的 IntelligentDevice，
     * 于是 Android、Ios、Computer 都能传进来 —— 这就是继承带来的"通用参数"。
     * 如果参数写成 Android，那 Ios 和 Computer 就传不进来了。
     */
    private static void show(IntelligentDevice device) {
        System.out.println("  品牌 = " + device.getBrand() + "，价格 = " + device.getPrice());
    }
}
