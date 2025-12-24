package com.rental.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.rental.util.DBConnection;

public class ReportService {

    // Total Revenue Report
    public void showTotalRevenue() {

        String sql = "SELECT SUM(total_amount) FROM bookings";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                double revenue = rs.getDouble(1);
                System.out.println("Total Revenue Generated: ₹" + revenue);
            }

        } catch (Exception e) {
            System.out.println("Error generating revenue report");
            e.printStackTrace();
        }
    }

    // Total Renting Reposrts
    public void showTotalRentals() {

        String sql = "SELECT COUNT(*) FROM bookings";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                int total = rs.getInt(1);
                System.out.println("Total Rentals Done: " + total);
            }

        } catch (Exception e) {
            System.out.println("Error generating total rentals report");
            e.printStackTrace();
        }
    }

    // Active Renting Reports
    public void showActiveRentals() {

        String sql = "SELECT COUNT(*) FROM bookings WHERE return_date IS NULL";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                int active = rs.getInt(1);
                System.out.println("Currently Rented Vehicles: " + active);
            }

        } catch (Exception e) {
            System.out.println("Error generating active rentals report");
            e.printStackTrace();
        }
    }

    // Most frequentl customer report
    public void showMostFrequentCustomer() {

        String sql = "SELECT customer_id, COUNT(*) AS total_rentals " +
                     "FROM bookings " +
                     "GROUP BY customer_id " +
                     "ORDER BY total_rentals DESC " +
                     "LIMIT 1";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                System.out.println(
                        "Most Frequent Customer: " +
                                rs.getString("customer_id") +
                                " (Rentals: " +
                                rs.getInt("total_rentals") + ")");
            } else {
                System.out.println("No rental data available.");
            }

        } catch (Exception e) {
            System.out.println("Error generating frequent customer report");
            e.printStackTrace();
        }
    }
}
