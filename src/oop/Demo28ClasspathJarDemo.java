package oop;

/**
 * 28 · Classpath 和 jar
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → classpath和jar》
 *
 * 本节是命令行知识，代码部分很少，主要记命令：
 *
 * 编译到指定目录：  javac -d ../out oop/Demo28ClasspathJarDemo.java
 * 指定 classpath 运行：java -cp ../out oop.Demo28ClasspathJarDemo
 * 多个路径（macOS/Linux 用冒号，Windows 用分号）：java -cp ../out:lib/a.jar:lib/b.jar Main
 *
 * 打包成 jar：
 *   jar --create --file app.jar --main-class oop.Demo28ClasspathJarDemo -C ../out .
 *   java -jar app.jar
 *
 * 解包 / 看内容：
 *   jar --list --file app.jar
 *   jar --extract --file app.jar
 *
 * 本节要自己补的内容：
 *   1. classpath 是什么：JVM 找 .class 文件的搜索路径
 *   2. 默认 classpath 是当前目录（.）
 *   3. jar 本质是 zip，里面是 .class + META-INF/MANIFEST.MF
 *   4. MANIFEST.MF 里的 Main-Class 决定 java -jar 的入口
 */
public class Demo28ClasspathJarDemo {

    public static void main(String[] args) {
        System.out.println("classpath 演示：先 javac 编译，再用 java -cp 运行");
        // TODO 练习：把这个文件打成 jar，用 java -jar 跑起来
    }
}
