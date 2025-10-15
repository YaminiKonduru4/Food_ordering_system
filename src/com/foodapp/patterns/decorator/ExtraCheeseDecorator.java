package com.foodapp.patterns.decorator;
public class ExtraCheeseDecorator extends OrderDecorator {
    public ExtraCheeseDecorator(OrderComponent order){
        super(order);
    }
    @Override public String getDescription(){
        return order.getDescription() + " + Extra Cheese";
    }
    @Override public double getCost(){
        return order.getCost() + 50.0;
    }
}
