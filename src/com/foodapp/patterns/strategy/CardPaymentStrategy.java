package com.foodapp.patterns.strategy;
import com.foodapp.model.Order;
import com.foodapp.model.User;
import com.foodapp.patterns.adapter.CardGatewayAdapter;
import com.foodapp.patterns.adapter.VisaProcessor;
import com.foodapp.patterns.adapter.MasterCardProcessor;
import com.foodapp.patterns.adapter.PaymentGateway;
public class CardPaymentStrategy implements PaymentStrategy {
    private final String provider;
    public CardPaymentStrategy(String provider){
        this.provider = provider;
    }
    @Override public boolean pay(Order order, User user){
        PaymentGateway gateway;
        if("VISA".equalsIgnoreCase(provider)){
            gateway = new CardGatewayAdapter(new VisaProcessor());
        } else {
            gateway = new CardGatewayAdapter(new MasterCardProcessor());
        }
        boolean ok = gateway.pay(order.calculateTotal(), user);
        System.out.println("CardPaymentStrategy: provider="+provider+" result="+ok);
        return ok;
    }
}
