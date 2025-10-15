package com.foodapp.patterns.adapter;
public class GooglePayApi {
    public boolean transfer(String upiId, double amount){
        System.out.println("GooglePayApi: transfer " + amount + " from " + upiId);
        return true;
    }
}
