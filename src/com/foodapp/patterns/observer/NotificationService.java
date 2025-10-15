package com.foodapp.patterns.observer;
import com.foodapp.model.Order;
import com.foodapp.model.OrderStatus;
public class NotificationService implements OrderListener {
    private static final NotificationService INSTANCE = new NotificationService();
    private NotificationService(){

    }
    public static NotificationService getInstance(){
        return INSTANCE;
    }
    @Override public void onStatusChange(Order order, OrderStatus oldStatus, OrderStatus newStatus){
        System.out.println("[NotificationService] Order " + order.getId() + " status: " + newStatus);
    }
}
