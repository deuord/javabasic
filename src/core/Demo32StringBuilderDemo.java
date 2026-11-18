package core;

/**
 * 32 · StringBuilder
 *
 * 对应：廖雪峰《Java核心类 → StringBuilder》
 *
 * 本节要自己补的内容：
 *   1. 为什么需要它：String 不可变，循环里 += 会不停造新对象
 *   2. 常用 API：append / insert / delete / deleteCharAt / replace / reverse / toString
 *   3. 链式调用：sb.append("a").append("b")，因为每个方法返回 this
 *   4. 预设容量 new StringBuilder(1000) 可以少扩容
 *   5. StringBuilder 线程不安全；StringBuffer 线程安全但慢，现在基本用 StringBuilder
 *
 * 易错点：
 *   - StringBuilder 不是 String，要输出/比较前先 toString()
 *   - 频繁拼接时才用它，偶尔一两次 + 反而更直观
 */
public class Demo32StringBuilderDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
