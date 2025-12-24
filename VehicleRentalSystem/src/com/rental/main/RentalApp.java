package com.rental.main;

import java.util.List;
import java.util.Scanner;

import com.rental.model.Vehicle;
import com.rental.service.RentalService;
import com.rental.service.ReportService;

public class RentalApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RentalService service = new RentalService();
        ReportService reportService = new ReportService(); // ✅ REPORT OBJECT

        while (true) {
            System.out.println("\n===== VEHICLE RENTAL SYSTEM =====");
            System.out.println("1. Show Available Vehicles");
            System.out.println("2. Rent Vehicle");
            System.out.println("3. Return Vehicle");
            System.out.println("4. Show Reports");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.println("\n--- Available Vehicles ---");
                    List<Vehicle> list = service.getAvailableVehicles();
                    for (Vehicle v : list) {
                        System.out.println(
                                v.getVehicleId() + " - " +
                                        v.getType() + " - " +
                                        v.getModel());
                    }
                    break;

                case 2:
                    System.out.print("Enter Vehicle ID: ");
                    String vId = sc.nextLine();

                    System.out.print("Enter Customer ID: ");
                    String cId = sc.nextLine();

                    service.rentVehicle(vId, cId);
                    break;

                case 3:
                    System.out.print("Enter Vehicle ID to return: ");
                    String rId = sc.nextLine();

                    service.returnVehicle(rId);
                    break;

                case 4:
                    System.out.println("\n--- REPORTS ---");
                    reportService.showTotalRevenue();
                    reportService.showTotalRentals();
                    reportService.showActiveRentals();
                    reportService.showMostFrequentCustomer();
                    break;

                case 5:
                    System.out.println("Thanks For Using Our Services!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }
}
