package oop;

/**
 * 29 · class 版本
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → class版本》
 *
 * 查看字节码版本：javap -v oop/Demo29ClassVersionDemo.class | head -5
 * 会看到：major version: 69（对应 JDK 25）
 *
 * major version 对照表（记法：JDK 版本 + 44）：
 *   Java 8 = 52    Java 11 = 55   Java 17 = 61
 *   Java 21 = 65   Java 25 = 69
 *
 * 本节要自己补的内容：
 *   1. 高版本 JDK 编译出的 class 不能被低版本 JVM 运行
 *      （报错：UnsupportedClassVersionError ... has been compiled by a more
 *        recent version of the Java Runtime）
 *   2. 用 --release 8 编译出兼容 Java 8 的字节码
 *   3. 交叉编译的意义：生产环境 JDK 版本往往比开发机低
 *
 * 易错点：
 *   - -source 8 -target 8 不检查 API，--release 8 才真正模拟 Java 8
 */
public class Demo29ClassVersionDemo {

    public static void main(String[] args) {
        System.out.println("当前 JDK 版本: " + System.getProperty("java.version"));
        System.out.println("当前 class 版本: " + System.getProperty("java.class.version"));
        // TODO 运行上面两行，再比较 javap -v 输出的 major version
    }
}
