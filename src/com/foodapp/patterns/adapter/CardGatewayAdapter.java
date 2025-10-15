package com.foodapp.patterns.adapter;
import com.foodapp.model.User;
public class CardGatewayAdapter implements PaymentGateway {
    private final Object processor;
    public CardGatewayAdapter(Object processor){
        this.processor = processor;
    }

    @Override public boolean pay(double amount, User user){
        if(processor instanceof VisaProcessor){
            return ((VisaProcessor)processor).makeCardPayment(user.getCardNumber(), amount);
        }
        if(processor instanceof MasterCardProcessor){
            return ((MasterCardProcessor)processor).authorizeTransaction(user.getCardNumber(), amount);
        }
        System.out.println("CardGatewayAdapter: unsupported processor"); return false;
    }
}
