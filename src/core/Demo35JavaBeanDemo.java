package core;

/**
 * 35 · JavaBean
 *
 * 对应：廖雪峰《Java核心类 → JavaBean》
 *
 * 本节要自己补的内容：
 *   1. 定义：private 字段 + 无参构造方法 + 每个字段一对 getter/setter
 *   2. 命名规范：getXxx / setXxx；boolean 用 isXxx
 *   3. 为什么要这套规矩：反射、框架（Spring/Jackson/JSP）靠方法名找属性
 *   4. 只读属性：只写 getter；只写属性：只写 setter
 *   5. 和 record 对比：JavaBean 啰嗦但可变、兼容老框架；record 简洁但不可变
 *
 * 易错点：
 *   - getter 写错名字（getname 而不是 getName），框架就找不到这个属性
 *   - 字段名叫 isRunning，boolean 的 getter 会变成 isRunning()，容易和字段重名混乱
 */
public class Demo35JavaBeanDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习：先写一个 Person Bean，再用它
    }
}
