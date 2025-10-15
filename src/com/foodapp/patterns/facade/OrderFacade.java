package com.foodapp.patterns.facade;
import com.foodapp.model.Order;
import com.foodapp.model.User;
import com.foodapp.model.MenuItem;
import com.foodapp.service.OrderService;
import com.foodapp.service.DeliveryService;
import com.foodapp.patterns.strategy.PaymentStrategy;
import com.foodapp.patterns.factory.PaymentFactory;
import com.foodapp.patterns.decorator.*;
import com.foodapp.patterns.observer.NotificationService;
import java.util.List;
public class OrderFacade {
    private final OrderService orderService;
    private final DeliveryService deliveryService;
    public OrderFacade(OrderService orderService, DeliveryService deliveryService){
        this.orderService = orderService; this.deliveryService = deliveryService;
    }
    public Order placeOrder(User user, List<MenuItem> items, String paymentMethod, String provider, List<String> extras){
        if(items==null || items.isEmpty())
            throw new IllegalArgumentException("Cart empty");
        Order order = orderService.createOrder(user.getId());
        for(MenuItem m: items)
            orderService.addItem(order, m);
        // decorate
        OrderComponent base = new BaseOrder(items);
        OrderComponent finalOrder = base;
        if(extras!=null){
            for(String ex: extras){
                if("CHEESE".equalsIgnoreCase(ex))
                    finalOrder = new ExtraCheeseDecorator(finalOrder);
                if("DRINK".equalsIgnoreCase(ex))
                    finalOrder = new ExtraDrinkDecorator(finalOrder);
                if("COMBO".equalsIgnoreCase(ex))
                    finalOrder = new ComboMealDecorator(finalOrder);
            }
        }
        double total = finalOrder.getCost();
        System.out.println("Facade: Final amount to charge = " + total);
        // payment
        PaymentStrategy strat = PaymentFactory.get(paymentMethod, provider);
        boolean paid = strat.pay(order, user);
        if(!paid){
            orderService.updateStatus(order, com.foodapp.model.OrderStatus.PAYMENT_FAILED);
            throw new RuntimeException("Payment failed"); }
        orderService.updateStatus(order, com.foodapp.model.OrderStatus.PREPARING);
        // delivery
        deliveryService.assignDeliveryPartner(order);
        // notify
        order.addListener(NotificationService.getInstance());
        return order;
    }
}
