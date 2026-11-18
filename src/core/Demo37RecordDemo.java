package core;

/**
 * 37 · 记录类（Record，JDK 16 正式）
 *
 * 对应：廖雪峰《Java核心类 → 记录类》
 *
 * 本节要自己补的内容：
 *   1. 语法：public record Point(int x, int y) { }
 *   2. 编译器自动生成：全参构造器、x()/y() 访问器、equals、hashCode、toString
 *   3. 字段是 private final，不可变；没有 setter
 *   4. 可以加自定义方法、静态方法、紧凑构造器（做参数校验）
 *   5. 和 JavaBean 对比：代码量、可变性、适用场景（DTO / 值对象）
 *
 * 易错点：
 *   - 访问器是 x() 不是 getX()，老框架（如某些 JSON 库）可能不认
 *   - record 不能继承别的类（已经隐式继承 Record），但可以实现接口
 */
public class Demo37RecordDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
