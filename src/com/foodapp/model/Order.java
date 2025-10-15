package com.foodapp.model;

import java.util.*;
import com.foodapp.patterns.observer.OrderListener;

public class Order {
    private final String id;
    private final String userId;
    private final List<MenuItem> items = new ArrayList<>();
    private String assignedDeliveryPartnerId;
    private OrderStatus status = OrderStatus.PLACED;
    private final List<OrderListener> listeners = new ArrayList<>();

    public Order(String id, String userId){
        this.id=id;
        this.userId=userId;
    }
    public String getId(){
        return id;
    }
    public String getUserId(){
        return userId;
    }
    public List<MenuItem> getItems(){
        return items;
    }
    public void addItem(MenuItem m){
        items.add(m);
        notifyListeners(status, status);
    }
    public double calculateTotal(){
        return items.stream().mapToDouble(MenuItem::getPrice).sum();
    }
    public OrderStatus getStatus(){
        return status;
    }
    public void setStatus(OrderStatus newStatus){
        OrderStatus old = this.status;
        this.status = newStatus;
        notifyListeners(old,newStatus);
    }
    public void assignDeliveryPartner(String pid){
        this.assignedDeliveryPartnerId = pid;
        notifyListeners(status,status);
    }
    public String getAssignedDeliveryPartnerId(){
        return assignedDeliveryPartnerId;
    }
    public void addListener(OrderListener l){
        listeners.add(l);
    }
    public void removeListener(OrderListener l){
        listeners.remove(l);
    }
    private void notifyListeners(OrderStatus oldStatus, OrderStatus newStatus){
        for(OrderListener l: listeners){
            try{
                l.onStatusChange(this, oldStatus, newStatus);
            } catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}
