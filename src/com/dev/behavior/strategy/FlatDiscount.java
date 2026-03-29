package com.dev.behavior.strategy;

public class FlatDiscount  implements IDiscountStrategy{

    private int flat_discount;

    public FlatDiscount(int flat_discount) {
        this.flat_discount = flat_discount;
    }

    @Override
    public double applyDiscount(double amount) {
        return  Math.max(0, amount - flat_discount);
    }
}
