package oop.encapsulation;

/**
 * private 封装练习：Student
 *
 * 要点：
 *   1. 字段用 private 藏起来，外部只能通过 setter/getter 访问
 *   2. setter 里必须写 this.字段 = 参数；少了 this 就是"参数给自己赋值"，字段不变
 *   3. setter 里可以做合法性校验（比如年龄不能为负）
 *   4. getter 让外部能读，但读到的仍然是值（基本类型）或引用（对象类型）
 */
public class Student {
    // 1. 私有字段：外部不能直接 student.name 访问
    private String name;
    private int age;
    private double height;
    private double weight;
    private String grade;

    // 2. 无参构造方法（不写的话编译器会自动生成，这里显式写出来方便你看）
    public Student() {
    }

    // 3. 带全部字段的构造方法，创建对象时一次性赋好值
    public Student(String name, int age, double height, double weight, String grade) {
        setName(name);
        setAge(age);
        setHeight(height);
        setWeight(weight);
        setGrade(grade);
    }

    // 4. 学生自己的行为
    public void study() {
        // 在类内部可以直接用私有字段，不需要 getter
        System.out.println(name + "正在学习，年级是" + grade);
    }

    // 5. getter / setter：外部读写私有字段的唯一通道
    public String getName() {
        return name;
    }

    public void setName(String name) {
        // this.name 指字段，右边的 name 是参数，不能少 this
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        // setter 里顺手做校验：年龄必须在 0~120 之间
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("年龄不合法: " + age);
        }
        this.age = age;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("身高必须为正数: " + height);
        }
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("体重必须为正数: " + weight);
        }
        this.weight = weight;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    // 6. 一次性打印所有字段，方便观察封装后的结果
    public void printInfo() {
        System.out.println("姓名:" + name + " 年龄:" + age + " 身高:" + height
                + " 体重:" + weight + " 年级:" + grade);
    }
}
