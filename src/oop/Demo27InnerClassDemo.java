package oop;

/**
 * 27 · 内部类（Inner Class）
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → 内部类》
 *
 * 本节要自己补的内容：
 *   1. 成员内部类：定义在类里，持有外部类实例的引用（Outer.this）
 *   2. 静态嵌套类 static class：不持有外部实例，更像"命名空间"
 *   3. 局部内部类：定义在方法里，作用域仅限该方法
 *   4. 匿名内部类：new Interface() { ... }，一次性实现，最常用
 *   5. 编译产物是 Outer$Inner.class，$ 号是编译器加的
 *
 * 易错点：
 *   - 匿名内部类访问局部变量时，变量必须"事实上的 final"（effectively final）
 *   - 内部类里要用外部类的 this，要写 Outer.this
 */
public class Demo27InnerClassDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
