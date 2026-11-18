package core;

/**
 * 34 · 包装类型
 *
 * 对应：廖雪峰《Java核心类 → 包装类型》
 *
 * 本节要自己补的内容：
 *   1. 八个包装类：Byte / Short / Integer / Long / Float / Double / Character / Boolean
 *   2. 为什么需要：泛型只能装对象、集合不能装基本类型、可以表示 null
 *   3. 装箱 valueOf / 拆箱 xxxValue；自动装箱是编译器帮你调 valueOf
 *   4. 常用静态方法：Integer.parseInt("123") / Integer.valueOf("123") / Integer.toString(123)
 *   5. Integer 缓存 -128~127（前面演示过 127 是 true、128 是 false）
 *   6. 所以包装类比较内容必须用 equals，不能用 ==
 *   7. Number 是它们的父类，可以统一处理
 *
 * 易错点：
 *   - Integer 为 null 时参与运算/比较会拆箱 → NullPointerException
 *   - parseInt 遇到非数字抛 NumberFormatException
 */
public class Demo34WrapperTypeDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
