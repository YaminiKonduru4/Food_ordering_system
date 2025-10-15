package com.foodapp.service;
import com.foodapp.model.Order;
import com.foodapp.model.OrderStatus;
import java.util.*;
public class DeliveryService {
    private final List<DeliveryPartner> partners = new ArrayList<>();
    public DeliveryService(){ partners.add(new DeliveryPartner("DP-1","Ramesh")); partners.add(new DeliveryPartner("DP-2","Sita")); }
    public Optional<DeliveryPartner> findAvailable(){ return partners.stream().filter(DeliveryPartner::isAvailable).findFirst(); }
    public void assignDeliveryPartner(Order o){
        Optional<DeliveryPartner> p = findAvailable();
        if(p.isPresent()){
            DeliveryPartner dp = p.get();
            dp.setAvailable(false);
            o.assignDeliveryPartner(dp.getId());
            o.setStatus(OrderStatus.OUT_FOR_DELIVERY);
            System.out.println("Assigned delivery partner: " + dp.getName() + " -> order " + o.getId());
        } else {
            System.out.println("No delivery partner available for order " + o.getId());
        }
    }
}
class DeliveryPartner {
    private final String id; private final String name; private boolean available = true;
    public DeliveryPartner(String id, String name){ this.id=id; this.name=name; }
    public String getId(){return id;} public String getName(){return name;} public boolean isAvailable(){return available;} public void setAvailable(boolean v){ this.available=v; }
}
