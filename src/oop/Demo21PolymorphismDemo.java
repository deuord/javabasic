package oop;

/**
 * 21 · 多态（Polymorphism）
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → 多态》
 *
 * 本节要自己补的内容：
 *   1. 父类引用指向子类对象：Animal a = new Dog();
 *   2. 运行时动态绑定：调用的方法由"对象的实际类型"决定，不是变量类型
 *   3. 向上转型（自动）与向下转型（强制），配合 instanceof 判断
 *   4. @Override 注解：让编译器帮你检查是不是真的重写了
 *   5. 多态的价值：写一次代码，对所有子类生效（开闭原则）
 *
 * 易错点：
 *   - 字段没有多态：a.field 永远取父类那份
 *   - 向下转型转错了抛 ClassCastException，先用 instanceof 判断
 */
public class Demo21PolymorphismDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
