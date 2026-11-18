package oop;

/**
 * 30 · 模块（Module，JDK 9+）
 *
 * 对应：廖雪峰《面向对象编程 → 面向对象基础 → 模块》
 *
 * 注意：模块的核心不是 .java 类，而是另一个特殊文件 module-info.java，
 *      它必须放在源码根目录，内容长这样：
 *
 *        module com.example.app {
 *            requires java.base;          // 依赖哪些模块
 *            requires java.sql;
 *            exports com.example.app.api; // 对外暴露哪些包
 *        }
 *
 * 本节要自己补的内容：
 *   1. 模块是 JDK 9 引入的"比包更大"的组织单位
 *   2. requires / exports / opens / provides ... with ...
 *   3. JDK 自己也模块化了：$JAVA_HOME/jmods 下全是 .jmod
 *   4. 编译带模块的代码用 --module-path，不再是 -cp
 *
 * 建议：初学阶段可以先跳过这一章，等写真实项目、需要 jlink 裁剪运行时再回来看。
 *       在 src 下真的放 module-info.java 会让整个项目变成模块项目，
 *       影响平时的 javac/java 命令，所以这个练习建议单独建一个项目做。
 */
public class Demo30ModuleDemo {

    public static void main(String[] args) {
        System.out.println("模块化：详见本文件注释，建议单独建项目练习");
        // TODO 等真正需要时再回来
    }
}
