package oop.shop;

/**
 * 优惠策略（抽象类）
 *
 * 为什么用抽象类而不是接口？
 *   - 接口只声明"有什么方法"，没有状态
 *   - 抽象类可以有**字段**（这里是 name）和**已经写好的方法**（这里是 describe()），
 *     只把真正变化的那部分（calculate）留给子类
 *
 * 这种"父类定好骨架、子类填关键步骤"的写法叫**模板方法模式**，
 * Spring 里到处都是（JdbcTemplate、RestTemplate……）。
 *
 * 抽象类的两条铁律：
 *   1. abstract 类不能 new，只能被继承
 *   2. 有 abstract 方法的类，自己必须声明成 abstract
 */
public abstract class Discount {

    /** 抽象类可以有普通字段 —— 接口做不到这一点 */
    protected String name;

    public Discount(String name) {
        this.name = name;
    }

    /**
     * 抽象方法：只有声明没有方法体。
     * 子类**必须**实现，否则子类也得声明成 abstract。
     */
    public abstract double calculate(double original);

    /**
     * 普通方法：抽象类里已经写好的逻辑，子类直接继承使用。
     * 注意它调用了抽象方法 calculate —— 父类不知道具体怎么算，
     * 但知道"一定有这么个方法可以调"，运行时自动落到子类的实现上。
     *
     * 这就是抽象类 + 多态配合的威力。
     */
    public void describe(double original) {
        double after = calculate(original);
        System.out.printf("  %s：原价 %.2f → 实付 %.2f（省 %.2f）%n",
                name, original, after, original - after);
    }
}
