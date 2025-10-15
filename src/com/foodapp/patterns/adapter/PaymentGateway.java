package com.foodapp.patterns.adapter;
import com.foodapp.model.User;
public interface PaymentGateway {
    boolean pay(double amount, User user);
}
