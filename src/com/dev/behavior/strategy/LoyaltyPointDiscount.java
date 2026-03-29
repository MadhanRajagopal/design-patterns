package com.dev.behavior.strategy;

public class LoyaltyPointDiscount  implements IDiscountStrategy{

    private int points;

    public LoyaltyPointDiscount(int points) {
        this.points = points;
    }

    @Override
    public double applyDiscount(double amount) {
        return Math.max(0, amount - points);
    }
}
