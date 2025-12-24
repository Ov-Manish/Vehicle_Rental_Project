package com.rental.model; 
public class Bike extends Vehicle{
    public Bike(String vehicleID , String model,double rentPerDay,String status){
        super(vehicleID,"Bike" , model , rentPerDay , status);
}

public String toCSVString(){
    // creating the csv file format with our data : 
    // %s  = string type ,
    // %.2f = float type,
    return String.format("%s,%s,%s,%.2f,%s", 
    getVehicleId(),
    getType(),
    getModel(),
    getRentPerDay(),
    getStatus()
    );
    
}
}
