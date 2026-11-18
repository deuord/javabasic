package oop;

/**
 * 25 · 包（Package）
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → 包》
 *
 * 本节要自己补的内容：
 *   1. package 声明必须是文件第一行（注释除外），且要对应目录结构
 *   2. 包名规范：全小写、域名倒写，如 com.example.app
 *   3. import 导入其他包的类；同一个包里的类不用 import
 *   4. 两个包里有同名类时，用全限定名 com.a.Person / com.b.Person
 *   5. 包私有（不写修饰符）：只有同一个包的类能访问
 *   6. 编译运行要带包名：javac -d ../out oop/Demo25PackageDemo.java && java -cp ../out oop.Demo25PackageDemo
 *
 * 易错点：
 *   - public 类必须和文件名一致，且一个文件只能有一个 public 类
 *   - 包名和目录不一致时，javac 能过但 java 找不到类
 */
public class Demo25PackageDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习：可以再建 oop/sub/ 子包放个类试试 import
    }
}
