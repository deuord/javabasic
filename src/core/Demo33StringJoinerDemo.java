package core;

/**
 * 33 · StringJoiner
 *
 * 对应：廖雪峰《Java核心类 → StringJoiner》
 *
 * 本节要自己补的内容：
 *   1. 专门用来"把多个字符串用分隔符连起来"
 *   2. 构造：new StringJoiner(", ", "[", "]")  // 分隔符、前缀、后缀
 *   3. add() 添加；合并两个 joiner 用 merge()
 *   4. 一个都没 add 时的空值处理：setEmptyValue("(空)")
 *   5. 对比：String.join(",", list) 更简洁，但只能指定分隔符
 *   6. 典型场景：拼接 SQL 的 IN 列表、生成 CSV、打印数组
 *
 * 易错点：
 *   - 不 add 直接 toString() 得到的是 "[]"（前后缀还在），不是空串
 */
public class Demo33StringJoinerDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
