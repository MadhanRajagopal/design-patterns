package com.dev.behavior.strategy;

public class PercentageDiscount  implements IDiscountStrategy{

    private final int percentageDiscount;

    public PercentageDiscount(int percentageDiscount) {
        if (percentageDiscount < 0 || percentageDiscount > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        this. percentageDiscount = percentageDiscount;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount * (100 - percentageDiscount) / 100;
    }
}
