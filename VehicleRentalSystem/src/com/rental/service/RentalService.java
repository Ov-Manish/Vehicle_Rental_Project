package com.rental.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.rental.model.Customer;
import com.rental.model.Vehicle;

public class RentalService {

    private FileService fileService;

    public RentalService() {
        fileService = new FileService();
    }

     // get available vehicles
    
    public List<Vehicle> getAvailableVehicles() {

        List<Vehicle> available = new ArrayList<>();

        List<Vehicle> allVehicles = fileService.readVehicles();

        for (Vehicle v : allVehicles) {
            if (v.getStatus().equalsIgnoreCase("Available")) {
                available.add(v);
            }
        }

        return available;
    }

     //  Finding vehicle by ID
     
    public Vehicle getVehicleById(String vehicleId) {

        List<Vehicle> vehicles = fileService.readVehicles();

        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(vehicleId)) {
                return v;
            }
        }
        return null;
    }

     // Finding customer by ID
     
    public Customer getCustomerById(String customerId) {

        List<Customer> customers = fileService.readCustomerData();

        for (Customer c : customers) {
            if (c.getCustomerID().equalsIgnoreCase(customerId)) {
                return c;
            }
        }
        return null;
    }

    //  Renting Vehicle
     public boolean rentVehicle(String vehicleId, String customerId) {

        // 1. Check vehicle exists
        Vehicle vehicle = getVehicleById(vehicleId);

        if (vehicle == null) {
            System.out.println("Vehicle not found!");
            return false;
        }

        // 2. Check vehicle availability
        if (!vehicle.getStatus().equalsIgnoreCase("Available")) {
            System.out.println("This vehicle is already rented!");
            return false;
        }

        // 3. Check customer
        Customer customer = getCustomerById(customerId);

        if (customer == null) {
            System.out.println("Customer not found. Creating new customer...");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Contact Number: ");
            String contact = sc.nextLine();

            Customer newCustomer = new Customer(customerId, name, contact);

            // Save customer to DB
            fileService.addCustomer(newCustomer);

            System.out.println("Customer created successfully.");
        }

        // 4. Multi-rental vehicles check
        if (fileService.hasActiveRental(customerId)) {
            System.out.println(
                    "Customer already has a rented vehicle. Please return it first.");
            return false;
        }

        // 5. Rent vehicle
        fileService.updateVehicleStatus(vehicleId, "Rented");

        // Inserting the vehicle booking
        fileService.insertBooking(customerId, vehicleId, vehicle.getRentPerDay());

        System.out.println("Vehicle rented successfully.");
        return true;
    }

    //  Returning Vehicle
    
    public boolean returnVehicle(String vehicleId) {

        Vehicle vehicle = getVehicleById(vehicleId);

        if (vehicle == null) {
            System.out.println("Vehicle not found!");
            return false;
        }

        if (!vehicle.getStatus().equalsIgnoreCase("Rented")) {
            System.out.println("This vehicle is not rented!");
            return false;
        }

        //  1. Update booking (return_date + total_amount)
        fileService.completeBooking(vehicleId);

        // 2. Update vehicle status
        fileService.updateVehicleStatus(vehicleId, "Available");

        System.out.println("Vehicle returned successfully.");
        return true;
    }
 
    // Add Customer
     
    public void addCustomer(Customer customer) {
        fileService.addCustomer(customer);
    }
}
