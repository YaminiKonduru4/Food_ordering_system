package com.foodapp.patterns.adapter;
public class PhonePeApi {
    public boolean sendPayment(String upiId, double amount){
        System.out.println("PhonePeApi: send " + amount + " from " + upiId);
        return true;
    }
}
