package core;

/**
 * 40 · 常用工具类
 *
 * 对应：廖雪峰《Java核心类 → 常用工具类》
 *
 * 本节要自己补的内容：
 *   1. Math：abs / max / min / pow / sqrt / cbrt / floor / ceil / round / random
 *      （Math.random() 返回 [0,1) 的 double）
 *   2. Random：new Random() / nextInt(bound) / nextDouble()
 *      注意 nextInt(bound) 是 [0, bound)，要 1~100 就 nextInt(100) + 1
 *   3. Objects：equals / hash / hashCode / requireNonNull / isNull
 *   4. Arrays：toString / sort / fill / copyOf / asList / equals / binarySearch
 *   5. System：currentTimeMillis / nanoTime / arraycopy / getProperty
 *   6. UUID.randomUUID() 生成唯一 ID
 *
 * 易错点：
 *   - Math.round(-0.5) 是 0（向正无穷取整），不是 -1
 *   - Arrays.asList 返回的是固定长度的 List，add 会抛 UnsupportedOperationException
 */
public class Demo40CommonToolsDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
