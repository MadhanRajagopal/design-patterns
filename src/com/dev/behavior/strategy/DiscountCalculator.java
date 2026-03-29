package com.dev.behavior.strategy;

public class DiscountCalculator {

    private IDiscountStrategy strategy;

    public DiscountCalculator(IDiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(IDiscountStrategy strategy) {
        this.strategy = strategy;
    }


    public  double discount(double amount){
        return strategy.applyDiscount(amount);
    }
}
