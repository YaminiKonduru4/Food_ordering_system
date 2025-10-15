package com.foodapp.patterns.strategy;
import com.foodapp.model.Order;
import com.foodapp.model.User;
import com.foodapp.patterns.adapter.PaymentGateway;
import com.foodapp.patterns.adapter.UpiGatewayAdapter;
import com.foodapp.patterns.adapter.GooglePayApi;
import com.foodapp.patterns.adapter.PhonePeApi;
public class UpiPaymentStrategy implements PaymentStrategy {
    private final String provider;
    public UpiPaymentStrategy(String provider){
        this.provider = provider;
    }
    @Override public boolean pay(Order order, User user){
        PaymentGateway gateway;
        if("GPAY".equalsIgnoreCase(provider)){
            gateway = new UpiGatewayAdapter(new GooglePayApi());
        } else {
            gateway = new UpiGatewayAdapter(new PhonePeApi());
        }
        boolean ok = gateway.pay(order.calculateTotal(), user);
        System.out.println("UpiPaymentStrategy: provider="+provider+" result="+ok);
        return ok;
    }
}
