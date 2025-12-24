package com.rental.model;
public class Customer {
    private String customerID;
    private String name;
    private String contact;

    public Customer(String customerID , String name, String contact){
        this.customerID = customerID;
        this.name = name;
        this.contact = contact;
    }
    // Setter Methods : 
    public void setName(String name){
        this.name = name;
    }

    public void setContact(String contact){
        this.contact = contact;
    }
    // Getter Methods : 
    public String getCustomerID(){
        return customerID;
    }
    public String getCustomerName(){
        return name;
    }
    public String getCustomerContact(){
        return contact;
    }

    public String toCSVString(){
        return customerID + "," + name + "," + contact;
    }

}
