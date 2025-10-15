package com.foodapp.patterns.adapter;
import com.foodapp.model.User;
public class UpiGatewayAdapter implements PaymentGateway {
    private final Object api;
    public UpiGatewayAdapter(Object api){
        this.api = api;
    }
    @Override public boolean pay(double amount, User user){
        if(api instanceof GooglePayApi){
            return ((GooglePayApi)api).transfer(user.getUpiId(), amount);
        }
        if(api instanceof PhonePeApi){
            return ((PhonePeApi)api).sendPayment(user.getUpiId(), amount);
        }
        System.out.println("UpiGatewayAdapter: unsupported api"); return false;
    }
}
