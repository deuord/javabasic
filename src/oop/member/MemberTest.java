package oop.member;

/**
 * 测试入口：继承中成员变量的特点、this、super、就近原则
 *
 * 对应：黑马「继承中成员变量的特点」+「this 和 super」
 *
 * 运行：IDEA 点 main 左边绿三角，或
 *   java -cp out oop.member.MemberTest
 */
public class MemberTest {

    public static void main(String[] args) {

        // ═══ 1. 同名字段：两个独立的槽 ═══
        System.out.println("═══ 1. 同名字段：父类 name 和子类 name 互不影响 ═══");
        Student2 s = new Student2();
        s.name = "张三";            // 直接写 → 就近原则，改的是子类那个
        System.out.println();
        System.out.println("  s.name           = " + s.name);           // 子类的：张三
        System.out.println("  ((Person) s).name = " + ((Person) s).name);  // 父类的：人类
        System.out.println("  ↑ 两个值不同 → 证明是两个独立的字段，不是同一个\n");

        // ═══ 2. 局部变量 > 子类字段 > 父类字段 ═══
        System.out.println("═══ 2. 就近原则：三种 name 同时存在时谁赢 ═══");
        s.whatever("我是方法参数");
        System.out.println("  ↑ 直接写 name 拿到的是【局部变量】，不是字段\n");

        // ═══ 3. this.name 和 super.name ═══
        System.out.println("═══ 3. this.name vs super.name ═══");
        s.name = "李四";
        ((Person) s).name = "父类的名字";
        s.whatever("局部");
        System.out.println("  ↑ this.name 改子类那份，super.name 改父类那份，互不干扰\n");

        // ═══ 4. 不重名字段：只有一份，this/super/直接写都一样 ═══
        System.out.println("═══ 4. age 只有父类有 → 三写法等效 ═══");
        s.showAge();
        System.out.println();

        // ═══ 5. 子类独有字段：super 访问不到 ═══
        System.out.println("═══ 5. school 只有子类有 ═══");
        s.showSchool();
        System.out.println("  ↑ 想写 super.school 会编译报错：父类没有 school\n");

        // ═══ 6. 构造方法链：子类构造 → 父类构造 → 回来初始化子类字段 ═══
        System.out.println("═══ 6. 构造方法执行顺序（从上往下看）═══");
        Student2 s2 = new Student2("王五", "清华");
        System.out.println();
        System.out.println("  s2 子类 name = " + s2.name);
        System.out.println("  s2 父类 name = " + ((Person) s2).name);
        System.out.println("  s2 school    = " + s2.school);

        // ═══ 7. this(...) 和 super(...) 不能共存、必须在第一行 ═══
        System.out.println("\n═══ 7. this() 与 super() 的硬规则 ═══");
        System.out.println("  · this(...)  调本类另一个构造方法");
        System.out.println("  · super(...) 调父类构造方法");
        System.out.println("  · 两者都必须在构造方法的第一行，所以【不可能同时出现】");
        System.out.println("  · 都不写 → 编译器自动加一个 super()（无参）\n");

        // ═══ 8. this 作为一个"对象引用"传出去 ═══
        System.out.println("═══ 8. this 是真正的对象引用，能当参数传递 ═══");
        s.introduce();
    }
}
