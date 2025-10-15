package com.foodapp.patterns.strategy;
import com.foodapp.model.Order;
import com.foodapp.model.User;
public interface PaymentStrategy {
    boolean pay(Order order, User user);
}
