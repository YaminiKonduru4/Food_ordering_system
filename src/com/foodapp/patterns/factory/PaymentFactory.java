package com.foodapp.patterns.factory;
import com.foodapp.patterns.strategy.*;
public class PaymentFactory {
    public static PaymentStrategy get(String method, String provider){
        if(method==null)
            return new WalletPaymentStrategy();
        switch(method.toUpperCase()){
            case "CARD":
                return new CardPaymentStrategy(provider==null?"VISA":provider);
            case "UPI":
                return new UpiPaymentStrategy(provider==null?"GPAY":provider);
            case "WALLET":
                return new WalletPaymentStrategy();
            default:
                return new WalletPaymentStrategy();
        }
    }
}
