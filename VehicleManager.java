/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carwash;

/**
 *
 * @author zbook
 */
import java.io.*;
import java.util.ArrayList;
public class VehicleManager {
   
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private final String FILE = "vehicles.txt";
    private CustomerManager customerManager;

    public VehicleManager(CustomerManager customerManager) {
        this.customerManager = customerManager;
        loadFromFile();
    }

    // returns: 0 = ok, 1 = plate already exists, 2 = owner not found
    public int addVehicle(Vehicle v) {
        if (searchByPlate(v.getPlateNumber()) != null) return 1;
        if (customerManager.searchById(v.getOwnerId()) == null) return 2;
        vehicles.add(v);
        saveToFile();
        return 0;
    }

    public Vehicle searchByPlate(String plate) {
        for (Vehicle v : vehicles) {
            if (v.getPlateNumber().equalsIgnoreCase(plate)) return v;
        }
        return null;
    }

    public ArrayList<Vehicle> getVehiclesByOwner(int ownerId) {
        ArrayList<Vehicle> result = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getOwnerId() == ownerId) result.add(v);
        }
        return result;
    }

    public ArrayList<Vehicle> getAllVehicles() {
        return vehicles;
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Vehicle v : vehicles) {
                pw.println(v.toFileString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromFile() {
        vehicles.clear();
        File f = new File(FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                vehicles.add(new Vehicle(p[0], p[1], p[2], Integer.parseInt(p[3])));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
    

