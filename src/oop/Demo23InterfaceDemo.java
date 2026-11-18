package oop;

/**
 * 23 · 接口（Interface）
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → 接口》
 *
 * 本节要自己补的内容：
 *   1. interface 定义：里面的方法默认是 public abstract
 *   2. class 实现接口用 implements，一个类可以实现多个接口
 *   3. 接口里的字段默认是 public static final 常量
 *   4. default 方法（JDK 8+）：接口可以有带方法体的方法
 *   5. 接口可以继承接口（extends，可以多个）
 *   6. 面向接口编程：变量声明成接口，实现类随便换
 *
 * 易错点：
 *   - 实现接口的方法必须是 public（不能降低访问权限）
 *   - 接口不能 new，也不能有实例字段
 *   - 抽象类和接口怎么选：有状态/有构造逻辑用抽象类，纯契约用接口
 */
public class Demo23InterfaceDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
