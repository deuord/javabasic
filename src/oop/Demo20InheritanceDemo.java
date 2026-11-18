package oop;

/**
 * 20 · 继承（Inheritance）
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → 继承》
 *
 * 本节要自己补的内容：
 *   1. class 子类 extends 父类：单继承，只能有一个父类
 *   2. 子类自动拥有父类的字段和方法；protected 就是给子类用的
 *   3. super(...) 调用父类构造器；super.method() 调父类方法
 *   4. 子类构造器必须先调父类构造器（不写就隐式调父类无参构造器）
 *   5. final：final 类不能被继承，final 方法不能被重写
 *   6. 所有类最终都继承 Object（toString / equals / hashCode）
 *
 * 易错点：
 *   - 父类只写了带参构造器、没写无参构造器时，子类必须显式 super(参数)
 *   - Java 没有多继承，想"多个父类"要用接口
 */
public class Demo20InheritanceDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习：先写父类，再写子类
    }
}
