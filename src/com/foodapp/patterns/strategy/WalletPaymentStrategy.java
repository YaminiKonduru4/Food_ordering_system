package com.foodapp.patterns.strategy;
import com.foodapp.model.Order;
import com.foodapp.model.User;
public class WalletPaymentStrategy implements PaymentStrategy {
    @Override public boolean pay(Order order, User user){
        System.out.println("WalletPaymentStrategy: simulated payment for " + order.getId());
        return true;
    }
}
