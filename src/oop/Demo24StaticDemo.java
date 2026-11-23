package oop;

/**
 * 24 · 静态字段和静态方法
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → 静态字段和静态方法》
 *
 * 本节要自己补的内容：
 *   1. static 字段属于类，所有实例共享一份
 *   2. static 方法：通过类名调用，不能访问 this 和实例字段
 *   3. 静态初始化块 static { ... }，类加载时执行一次
 *   4. 常量写法：public static final
 *   5. 工具类：全静态方法 + private 构造器（禁止 new）
 *
 * 易错点：
 *   - main 方法就是 static 的，所以它里面不能直接调非静态方法
 *   - 静态字段被所有实例共享，改一处全变（多线程下还有可见性问题）
 */
public class
Demo24StaticDemo {

    public static void main(String[] args) {

        // TODO 在这里写你的练习
    }
}
