package oop.shop;

/**
 * 满减：满 threshold 减 amount
 */
public class FullReduction extends Discount {

    private final double threshold;
    private final double amount;

    public FullReduction(double threshold, double amount) {
        super("满" + (int) threshold + "减" + (int) amount);
        this.threshold = threshold;
        this.amount = amount;
    }

    @Override
    public double calculate(double original) {
        if (original >= threshold) {
            return original - amount;
        }
        return original;        // 没到门槛，不优惠
    }
}
