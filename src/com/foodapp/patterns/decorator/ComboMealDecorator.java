package com.foodapp.patterns.decorator;
public class ComboMealDecorator extends OrderDecorator {
    public ComboMealDecorator(OrderComponent order){
        super(order);
    }
    @Override public String getDescription(){
        return order.getDescription() + " + Combo";
    }
    @Override public double getCost(){
        return order.getCost() + 100.0;
    }
}
