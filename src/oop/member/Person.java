package oop.member;

/**
 * 父类：Person
 *
 * 对应：黑马「继承中成员变量的特点」+「this 和 super 关键字」
 *
 * 这个类故意和子类用了同名字段 name，
 * 是为了演示"同名字段其实是两个独立的存储槽"。
 */
public class Person {

    String name = "人类";     // ← 子类里也有一个叫 name 的字段

    int age = 18;             // ← 子类里没有 age，用来对比"不重名"的情况

    // ── 无参构造：用 this() 调本类的带参构造 ─────────────────────
    public Person() {
        this("无名氏");       // this(...) 必须在第一行
        System.out.println("    Person() 无参构造结束");
    }

    // ── 带参构造 ────────────────────────────────────────────────
    public Person(String name) {
        this.name = name;     // 这里的 this 是 Person 对象，改的是 Person 那个 name 槽
        System.out.println("    Person(String) 带参构造，name = " + name);
    }

    public void show() {
        System.out.println("    Person.show() → name = " + name + "，age = " + age);
    }
}
