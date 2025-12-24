package com.rental.model;
public class Car extends Vehicle {
    public Car(String vehicleID , String model,double rentPerDay,String status){
        super(vehicleID,"Car" , model , rentPerDay , status);
    }

    public String toCSVString(){
        // creating the csv file format with our data : 
        // %s  = string type ,
        // %.2f = float type,
        
             return String.format("%s,%s,%s,%.2f,%s", // inserting types string and double 
                getVehicleId(),
                getType(),
                getModel(),
                getRentPerDay(),
                getStatus());
    
    }
}
