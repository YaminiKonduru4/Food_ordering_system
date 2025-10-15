package com.foodapp;
import com.foodapp.model.*;
import com.foodapp.repository.InMemoryUserRepository;
import com.foodapp.service.*;
import com.foodapp.patterns.facade.OrderFacade;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== FoodApp Demo (plain Java project) ===");
        InMemoryUserRepository userRepo = new InMemoryUserRepository();
        AuthService auth = new AuthService(userRepo);
        User u = auth.register("Yamini","yamini@example.com");
        u.setUpiId("yamini@upi"); u.setCardNumber("4111111111111111");
        System.out.println("Registered user: " + u.getId() + " ("+u.getEmail()+")");

        // menu
        MenuItem m1 = new MenuItem("MI-1","Margherita",200.0);
        MenuItem m2 = new MenuItem("MI-2","Veg Burger",120.0);
        MenuItem m3 = new MenuItem("MI-3","Pepsi",40.0);
        List<MenuItem> cart = List.of(m1,m2,m3);

        OrderService orderService = new OrderService();
        DeliveryService deliveryService = new DeliveryService();
        OrderFacade facade = new OrderFacade(orderService, deliveryService);

        // place order with extras
        try {
            Order order = facade.placeOrder(u, cart, "CARD", "VISA", List.of("CHEESE","DRINK"));
            System.out.println("Order placed: " + order.getId() + " status=" + order.getStatus());
            // simulate delivery done
            order.setStatus(com.foodapp.model.OrderStatus.DELIVERED);
            System.out.println("Order final status: " + order.getStatus());
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
