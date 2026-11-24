package oop.member;

/**
 * 子类：Student2
 *
 * 对应：黑马「继承中成员变量的特点」+「this、super」
 *
 * 这个类故意和父类 Person 使用了**同名字段 name**，用来演示：
 *   1. 字段没有"重写"，只有"隐藏" —— 父类的 name 和子类的 name 是两个独立的槽
 *   2. 直接写 name 时，就近原则先找到子类自己的那个
 *   3. super.name 才能拿到父类那个
 *   4. 局部变量（方法参数、方法内变量）优先级又高于字段
 */
public class Student2 extends Person {

    String name = "学生";     // ← 和父类同名字段：这不是重写，是"隐藏"

    String school = "黑马";    // ← 父类没有，不存在冲突

    public Student2() {
        // 第一行隐式调用 super()，也就是 Person() 无参构造
        super();               // 显式写出来，等同省略
        System.out.println("    Student2() 无参构造结束");
    }

    public Student2(String name, String school) {
        super(name);           // ① 先调父类带参构造，把 name 传给父类那个槽
        this.name = name + "（子类）";   // ② 再初始化子类自己的字段
        this.school = school;
        System.out.println("    Student2(String,String) 带参构造结束");
    }

    /** 演示三种 name 同时存在时谁赢 */
    public void whatever(String name) {
        System.out.println("      局部变量 name = " + name);        // 方法参数，最优先
        System.out.println("      this.name    = " + this.name);    // 子类字段
        System.out.println("      super.name   = " + super.name);   // 父类字段
    }

    /** 演示不重名字段：age 只有父类有 */
    public void showAge() {
        System.out.println("      age      = " + age);          // 不用 super，直接找到父类的
        System.out.println("      this.age = " + this.age);     // this.age 也是父类的那个
        System.out.println("      super.age = " + super.age);   // super.age 还是父类的那个
        System.out.println("      → 三者相同：因为子类没有 age，只有一份");
    }

    /** 演示子类自己的字段 */
    public void showSchool() {
        System.out.println("      school   = " + school);
        System.out.println("      this.school = " + this.school);
        // super.school      // ← 编译报错：父类没有 school
    }

    /**
     * 演示 this 是一个真正的对象引用，可以当参数传出去。
     * 打印 this 的地址，和外面打印 s 的地址是同一个。
     */
    public void introduce() {
        System.out.println("  在 introduce() 里打印 this  ：" + System.identityHashCode(this));
        Printer.printMe(this);        // 把 this 当参数传给另一个类
    }

    /** 另一个类，专门接收 Student2 对象 —— 证明 this 就是一个普通引用 */
    static class Printer {
        static void printMe(Student2 s) {
            System.out.println("  在 Printer 里打印收到的引用：" + System.identityHashCode(s));
            System.out.println("  拿到的名字 = " + s.name + "（能正常访问，说明是同一个对象）");
        }
    }
}
