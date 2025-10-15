package com.foodapp.patterns.decorator;
public class ExtraDrinkDecorator extends OrderDecorator {
    public ExtraDrinkDecorator(OrderComponent order){
        super(order);
    }
    @Override public String getDescription(){
        return order.getDescription() + " + Drink";
    }
    @Override public double getCost(){
        return order.getCost() + 30.0;
    }
}
