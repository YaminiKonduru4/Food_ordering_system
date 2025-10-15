package com.foodapp.service;
import com.foodapp.model.Order;
import com.foodapp.model.MenuItem;
import com.foodapp.model.OrderStatus;
import com.foodapp.repository.InMemoryOrderRepository;
import java.util.UUID;
public class OrderService {
    private final InMemoryOrderRepository repo = new InMemoryOrderRepository();
    public Order createOrder(String userId){
        String id = "ORD-"+UUID.randomUUID().toString().substring(0,8);
        Order o = new Order(id, userId);
        repo.save(o);
        return o;
    }
    public void addItem(Order o, MenuItem m){
        o.addItem(m);
        repo.save(o);
    }
    public void updateStatus(Order o, OrderStatus s){
        o.setStatus(s);
        repo.save(o);
    }
}
