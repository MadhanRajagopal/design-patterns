package com.dev.behavior.strategy;

public class Main {
    public static void main(String[] args) {

        LoyaltyPointDiscount loyaltyPointDiscount = new LoyaltyPointDiscount(100);

        FlatDiscount flatDiscount = new FlatDiscount(500);


        BOGODiscount bogoDiscount = new BOGODiscount(new Item(1,"demo",4));


        PercentageDiscount percentageDiscount = new PercentageDiscount(20);



        DiscountCalculator calculator = new DiscountCalculator(loyaltyPointDiscount);
        System.out.println("Applied [Loyalty Point Discount Strategy]");
        System.out.println(calculator.discount(1500));



        calculator.setStrategy(flatDiscount);
        System.out.println("Applied [Flat Discount Strategy]");
        System.out.println(calculator.discount(1500));



        calculator.setStrategy(bogoDiscount);
        System.out.println("Applied [Buy One Get One Free Strategy]");
        System.out.println(calculator.discount(1500));


        calculator.setStrategy(percentageDiscount);
        System.out.println("Applied [Percentage Discount Strategy]");
        System.out.println(calculator.discount(1500));



    }
}
