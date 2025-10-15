package com.foodapp.model;

public class User {
    private final String id;
    private String name;
    private String email;
    private String upiId;
    private String cardNumber; // demo only
    public User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public void setUpiId(String upiId){
        this.upiId = upiId;
    }
    public String getUpiId(){
        return upiId;
    }
    public void setCardNumber(String cardNumber){
        this.cardNumber = cardNumber;
    }
    public String getCardNumber(){
        return cardNumber;
    }
}
