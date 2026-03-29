package com.dev.behavior.strategy;



public class BOGODiscount implements IDiscountStrategy{

    private final  Item item;

    public BOGODiscount(Item item) {
        this.item = item;
    }

    @Override
    public double applyDiscount(double amount) {

        if(item.getQty()%2 ==0){

            return amount/2;

        }

        return 0;
    }
}
