package oop.athlete;

/**
 * 运动员与教练：继承 + 重写 + 接口能力 + 多态 综合演示
 *
 * 运行：java -cp out oop.athlete.Test
 */
public class Test {
    public static void main(String[] args) {

        // 1. 无参构造 + setter 赋值
        System.out.println("=== 1. 无参构造 + setter ===");
        PingpongPlayer pp = new PingpongPlayer();
        pp.setName("乒乓球员");
        pp.setAge(20);
        pp.study();
        pp.speak();                 // 接口 default 方法，实现类自动拥有
        System.out.println(pp.getName() + " / " + pp.getAge());

        // 2. 父类引用指向子类对象（多态）+ 带参构造的复用
        System.out.println("\n=== 2. 父类引用指向子类对象 ===");
        Person coach = new BasketballTeacher();   // 抽象父类变量装具体子类对象
        coach.setAge(35);
        coach.setName("教练");
        System.out.println(coach.getName() + " / " + coach.getAge());

        // 3. 重写：同样是运动员/教练，练的项目不同
        System.out.println("\n=== 3. 方法重写 ===");
        BasketballPlayer bp = new BasketballPlayer();
        bp.study();
        PingpongTeacher pt = new PingpongTeacher();
        pt.teach();
        BasketballTeacher bt = new BasketballTeacher();
        bt.teach();

        // 4. 接口是"能力"：谁 implements 谁会说英语
        System.out.println("\n=== 4. 接口能力 ===");
        pt.speak();                 // 乒乓球教练会英语
        // bp.speak();              // 篮球运动员不会英语：编译报错，注释掉
        System.out.println("乒乓球员 instanceof English = " + (pp instanceof English));
        System.out.println("篮球运动员 instanceof English = " + (bp instanceof English));

        // 5. 向上转型 + 多态：父类变量装子类对象，调用落到子类实现
        System.out.println("\n=== 5. 向上转型与多态 ===");
        Player up = pp;
        up.study();                 // 编译看左边 Player，运行看右边 PingpongPlayer
        Person person = bp;
        System.out.println("person 实际是 BasketballPlayer = "
                + (person.getClass() == BasketballPlayer.class));
    }
}
