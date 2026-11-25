package oop.alloop;

/**
 * alloop 包的测试入口：继承 + 方法重写 + 多态
 *
 * 对应：黑马 P104–P116「继承 / 权限修饰符 / 多态」
 *
 * 继承树：
 *   Person
 *     ├── Student ── MasterStudent、UndergraduateStudent
 *     └── Teacher ── GeneralTeacher、ProfessionalTeacher
 *
 * 运行：IDEA 点 main 左边绿三角，或
 *   java -cp out oop.alloop.AllOopTest
 */
public class AllOopTest {

    public static void main(String[] args) {

        // ═══ 1. 基类直接用法：private 字段只能通过 getter/setter 访问 ═══
        System.out.println("═══ 1. Person 基类：private 字段 + getter/setter ═══");
        Person person = new Person();
        person.setName("张三");
        person.setAge(18);
        System.out.println("  姓名 = " + person.getName() + "，年龄 = " + person.getAge());
        person.eatFood();
        person.sleep();
        // person.name = "李四";   // ← 编译报错：name 是 private，外部改不了
        System.out.println("  （字段是 private，外部只能走 setter，规则不会被绕过）\n");

        // ═══ 2. 多态核心：父类引用指向子类对象 ═══
        System.out.println("═══ 2. 多态：编译看左边，运行看右边 ═══");
        Student stu = new UndergraduateStudent();   // 左边 Student，右边 UndergraduateStudent
        stu.study();                                // 执行的是子类的重写版本
        stu = new MasterStudent();                  // 换一个对象，同一行代码结果不同
        stu.study();

        Teacher tea = new GeneralTeacher();
        tea.teach();
        tea = new ProfessionalTeacher();
        tea.teach();
        System.out.println();

        // ═══ 3. 继承来的方法 + 自己重写的方法并存 ═══
        System.out.println("═══ 3. 子类既能用继承的，也能用自己的 ═══");
        MasterStudent master = new MasterStudent();
        master.setName("小明");                     // 从 Person 继承的 setter
        master.setGrade("研二");                    // 从 Student 继承的 setter
        System.out.println("  " + master.getName() + "，" + master.getGrade());
        master.eatFood();                           // Person 的方法
        master.study();                             // 重写后的方法
        System.out.println();

        // ═══ 4. instanceof：沿继承链向上为 true ═══
        System.out.println("═══ 4. instanceof 判断 ═══");
        Student s = new UndergraduateStudent();
        System.out.println("  s instanceof Student            = " + (s instanceof Student));
        System.out.println("  s instanceof UndergraduateStudent = " + (s instanceof UndergraduateStudent));
        System.out.println("  s instanceof Person             = " + (s instanceof Person));
        // s instanceof Teacher  ← 编译报错（不兼容的类型: Student无法转换为Teacher）
        // 编译器能确定 Student 绝不可能是 Teacher，兄弟分支连 instanceof 都不让写。
        // 想验证"false"，得先把 s 向上转成 Object：
        Object obj = s;
        System.out.println("  ((Object) s) instanceof Teacher = " + (obj instanceof Teacher) + "  ← 兄弟分支，false");
        System.out.println();

        // ═══ 5. 一个方法处理一整族对象（继承+多态的实用价值）═══
        System.out.println("═══ 5. 一个方法接收 Person，处理所有子类 ═══");
        introduce(new MasterStudent());
        introduce(new GeneralTeacher());
        introduce(new Person());
    }

    /**
     * 参数写成最上层 Person，
     * 于是 Person、Student、Teacher 及它们的所有子类都能传进来。
     */
    private static void introduce(Person p) {
        System.out.print("  收到一个 " + p.getClass().getSimpleName() + "：");
        p.eatFood();
    }
}
