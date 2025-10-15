package com.foodapp.service;
import com.foodapp.patterns.strategy.PaymentStrategy;
import com.foodapp.model.Order;
import com.foodapp.model.User;
public class PaymentService {
    private final PaymentStrategy strategy;
    public PaymentService(PaymentStrategy strategy){
        this.strategy = strategy;
    }
    public boolean pay(Order order, User user){
        return strategy.pay(order, user);
    }
}
