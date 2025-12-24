package com.rental.model;
import java.util.*;
public abstract class Vehicle {
    private String vehicleID;
    private String type;
    private String model;
    private double rentPerDay;
    private String status;

    Vehicle(String vehicleID , String type,String model,double rentPerDay, String status){
        this.vehicleID = vehicleID;
        this.type = type;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.status = status;
    }

    // Setter Methods : 
    public void setVehicleRentPerDay(double rentPerDay){
        this.rentPerDay = rentPerDay;
    }
    public void setStatus(String status){
        this.status = status;
    }

    // Getter Methods : 
    public String  getVehicleId(){
        return vehicleID;
    }
    public String getType(){
        return type;
    }
    public String getModel(){
        return model;
    }
    public double getRentPerDay(){
        return rentPerDay;
    }
    public String getStatus(){
        return status;
    }

    public abstract String toCSVString();

}