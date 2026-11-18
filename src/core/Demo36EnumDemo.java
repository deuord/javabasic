package core;

/**
 * 36 · 枚举类
 *
 * 对应：廖雪峰《Java核心类 → 枚举类》
 *
 * 本节要自己补的内容：
 *   1. enum Season { SPRING, SUMMER, AUTUMN, WINTER } —— 编译后是 final class
 *   2. 枚举是类：可以有字段、构造方法、普通方法（构造器只能是 private）
 *   3. 常用方法：values() / valueOf("SPRING") / name() / ordinal() / compareTo()
 *   4. 用 switch 处理枚举最清晰
 *   5. 枚举实现接口、带属性的枚举（如每个枚举值绑定一个中文名）
 *   6. 枚举单例：最简单、最安全的单例写法
 *
 * 易错点：
 *   - valueOf 传错名字抛 IllegalArgumentException
 *   - ordinal() 依赖声明顺序，别拿它做持久化存储
 */
public class Demo36EnumDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
