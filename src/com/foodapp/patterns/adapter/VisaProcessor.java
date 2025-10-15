package com.foodapp.patterns.adapter;
public class VisaProcessor {
    public boolean makeCardPayment(String cardNumber, double amount){
        System.out.println("VisaProcessor: processing card " + mask(cardNumber) + " amount " + amount);
        return true;
    }
    private String mask(String c){
        if(c==null) return "xxxx";
        return c.length()>4? c.substring(c.length()-4):c;
    }
}
