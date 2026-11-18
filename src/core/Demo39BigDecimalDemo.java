package core;

/**
 * 39 · 大十进制 BigDecimal
 *
 * 对应：廖雪峰《Java核心类 → BigDecimal》
 *
 * 本节要自己补的内容：
 *   1. 为什么需要：0.1 + 0.2 != 0.3，double 表示不了十进制小数
 *   2. 必须用字符串构造：new BigDecimal("0.1")，用 double 构造会把误差带进来
 *   3. 运算：add / subtract / multiply / divide / setScale / stripTrailingZeros
 *   4. 除法必须指定精度和舍入：divide(b, 2, RoundingMode.HALF_UP)
 *   5. 比较用 compareTo（1.0 和 1.00 equals 是 false，compareTo 是 0）
 *   6. 金额计算的标准做法；数据库 decimal 字段对应它
 *
 * 易错点：
 *   - divide 除不尽且没指定精度 → ArithmeticException: Non-terminating decimal expansion
 *   - equals 会连精度一起比，判断相等要用 compareTo == 0
 */
public class Demo39BigDecimalDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
