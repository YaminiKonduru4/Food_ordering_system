package com.foodapp.patterns.observer;
import com.foodapp.model.Order;
import com.foodapp.model.OrderStatus;
public interface OrderListener {
    void onStatusChange(Order order, OrderStatus oldStatus, OrderStatus newStatus);
}
