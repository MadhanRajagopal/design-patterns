package com.dev.behavior.strategy;


import java.util.HashMap;
import java.util.Map;

enum UserType {
   NEW,PREMIUM
}
interface DiscountStrategy{
    String test();
}
record NewUserDiscount() implements DiscountStrategy {
    @Override
    public String test() {
        return "new";
    }
}

record PremiumUserDiscount() implements DiscountStrategy {
    @Override
    public String test() {
        return "Premium";
    }
}

public class Test {
    private static final Map<UserType, DiscountStrategy> strategies = new HashMap<>();

    static {
        strategies.put(UserType.NEW, new NewUserDiscount());
        strategies.put(UserType.PREMIUM, new PremiumUserDiscount());
    }
    public static void main(String[] args) {

        DiscountStrategy premium = getDiscount(UserType.PREMIUM);
        System.out.println(premium.test());


    }


    public static DiscountStrategy getDiscount(UserType type) {
        DiscountStrategy strategy = strategies.get(type);
        if (strategy == null) {
            throw new IllegalArgumentException("Invalid discount type");
        }
        return strategy;
    }
}
