package core;

/**
 * 38 · 大整数 BigInteger
 *
 * 对应：廖雪峰《Java核心类 → BigInteger》
 *
 * 本节要自己补的内容：
 *   1. long 最大约 922 亿亿，再大就得用 BigInteger（任意精度）
 *   2. 创建：new BigInteger("12345678901234567890") 或 BigInteger.valueOf(100)
 *   3. 运算都是方法：add / subtract / multiply / divide / mod / pow / abs / negate
 *   4. 比较用 compareTo，不用 ==
 *   5. 不可变：a.add(b) 返回新对象，a 本身不变
 *   6. 转回基本类型：intValue() / longValue() / intValueExact()（溢出会抛异常）
 *
 * 易错点：
 *   - 用 == 比较两个 BigInteger 是比地址，几乎永远 false
 *   - divide 是整除，余数要用 mod 或 divideAndRemainder
 */
public class Demo38BigIntegerDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
