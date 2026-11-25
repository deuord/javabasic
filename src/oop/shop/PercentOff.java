package oop.shop;

/**
 * 折扣：打 rate 折（0.8 表示八折）
 */
public class PercentOff extends Discount {

    private final double rate;

    public PercentOff(double rate) {
        super("打" + (int) (rate * 10) + "折");
        this.rate = rate;
    }

    @Override
    public double calculate(double original) {
        return original * rate;
    }
}
