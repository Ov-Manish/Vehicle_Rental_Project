package com.rental.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.rental.model.Bike;
import com.rental.model.Car;
import com.rental.model.Customer;
import com.rental.model.Vehicle;
import com.rental.util.DBConnection;

public class FileService {

   
    // Reading Vehicles from the Database
     
    public List<Vehicle> readVehicles() {

        List<Vehicle> vehicles = new ArrayList<>();

        String sql = "SELECT * FROM vehicles"; // query to get all the vehicles data

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String vehicleID = rs.getString("vehicle_id");
                String type = rs.getString("type");
                String model = rs.getString("model");
                double rentPerDay = rs.getDouble("rent_per_day");
                String status = rs.getString("status");
                
                if (type.equalsIgnoreCase("Car")) {
                    vehicles.add(new Car(vehicleID, model, rentPerDay, status));
                } else if (type.equalsIgnoreCase("Bike")) {
                    vehicles.add(new Bike(vehicleID, model, rentPerDay, status));
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading vehicles from database");
            e.printStackTrace();
        }

        return vehicles;
    }

    // Reading Customers from the Database
     
    public List<Customer> readCustomerData() {

        List<Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) 
                
                {

            while (rs.next()) {

                String customerID = rs.getString("customer_id");
                String name = rs.getString("name");
                String contact = rs.getString("contact");

                customers.add(new Customer(customerID, name, contact));
            }

        } catch (Exception e) {
            System.out.println("Error reading customers from database");
            e.printStackTrace();
        }

        return customers;
    }

    // Adding customer to the Database
     
    public void addCustomer(Customer customer) {

        String sql = "INSERT INTO customers (customer_id, name, contact) VALUES (?, ?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getCustomerID());
            ps.setString(2, customer.getCustomerName());
            ps.setString(3, customer.getCustomerContact());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error inserting customer into database");
            e.printStackTrace();
        }
    }

    // Checking the Updated Vehicle Status in Database

    public void updateVehicleStatus(String vehicleID, String status) {

        String sql = "UPDATE vehicles SET status = ? WHERE vehicle_id = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, vehicleID);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error updating vehicle status");
            e.printStackTrace();
        }
    }

// I DID CHANGE FROM HERE DELETE IT IF YOU NEED
    // Checking if customer already rented a vehicle
    public boolean hasActiveRental(String customerId) {

        String sql = "SELECT COUNT(*) FROM bookings WHERE customer_id = ? AND return_date IS NULL";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, customerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            System.out.println("Error checking active rental");
            e.printStackTrace();
        }

        return false;
    }


    public void insertBooking(String customerId, String vehicleId, double pricePerDay) {

        String sql = "INSERT INTO bookings (customer_id, vehicle_id, booking_date, return_date, price_per_day, total_amount) VALUES (?, ?, CURRENT_TIMESTAMP, NULL, ?, NULL)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, customerId);
            ps.setString(2, vehicleId);
            ps.setDouble(3, pricePerDay);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error inserting booking");
            e.printStackTrace();
        }
    }


    // Complete Booking
    public void completeBooking(String vehicleId) {

        String sql = "UPDATE bookings SET return_date = CURRENT_TIMESTAMP, total_amount = price_per_day WHERE vehicle_id = ? AND return_date IS NULL";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, vehicleId);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error completing booking");
            e.printStackTrace();
        }
    }

}
