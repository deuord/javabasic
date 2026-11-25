package oop.encapsulation;

/**
 * private 封装练习：测试类
 * 运行：IDEA 里点 main 左边的绿色三角
 */
public class Test {
    public static void main(String[] args) {
        // ===== 1. 用无参构造 + setter 一个个赋值 =====
        Student s1 = new Student();
        s1.setGrade("大一新生");
        s1.setName("张三");
        s1.setAge(18);
        s1.setHeight(1.83);
        s1.setWeight(60);

        System.out.println("===== 对象 s1 =====");
        s1.study();
        s1.printInfo();
        System.out.println("用 getter 读: " + s1.getName() + ", " + s1.getAge() + "岁");

        // ===== 2. 用带参构造一次性赋值 =====
        Student s2 = new Student("李四", 20, 1.75, 65, "大二");
        System.out.println("\n===== 对象 s2 =====");
        s2.study();
        s2.printInfo();

        // ===== 3. 两个对象各自独立，互不影响 =====
        System.out.println("\n===== 修改 s2 不影响 s1 =====");
        s2.setName("王五");
        s1.printInfo();
        s2.printInfo();

        // ===== 4. private 的校验：非法年龄会被拦住 =====
        System.out.println("\n===== 测试校验（会抛异常）=====");
        try {
            s1.setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("捕获到异常: " + e.getMessage());
        }
        System.out.println("s1 的年龄仍然是: " + s1.getAge());
    }
}
