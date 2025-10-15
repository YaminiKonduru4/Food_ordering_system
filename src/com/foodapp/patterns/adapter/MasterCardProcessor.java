package com.foodapp.patterns.adapter;
public class MasterCardProcessor {
    public boolean authorizeTransaction(String cardNumber, double amount){
        System.out.println("MasterCardProcessor: authorizing card " + mask(cardNumber) + " amount " + amount);
        return true;
    }
    private String mask(String c){
        if(c==null) return "xxxx";
        return c.length()>4? c.substring(c.length()-4):c; }
}
