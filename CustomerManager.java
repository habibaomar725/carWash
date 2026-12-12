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
public class CustomerManager {
    private ArrayList<Customer>
            customers=new ArrayList<>();
    private final String
            FILE="customer.text";
    public CustomerManager(){
        loadFromFile();
        
        
    }
    public boolean addCustomer(Customer c){
        if (searchById(c.getId())!=null){
            return false;
        }
        customers.add(c);
        saveToFile();
        return true;
        
    }
    public boolean updateCustomer(int id,String name,String phone,String address){
        Customer c=searchById(id);
        if(c==null) return false;
        c.setName(name);
        c.setPhone(phone);
        c.setAddress(address);
        saveToFile();
        return true;
    }
    public Customer searchById(int id) {
        for (Customer c : customers) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public ArrayList<Customer> searchByName(String name) {
        ArrayList<Customer> result = new ArrayList<>();
        for (Customer c : customers) {
            if (c.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(c);
            }
        }
        return result;
    }

    public ArrayList<Customer> getAllCustomers() {
        return customers;
    }

    public int getNextId() {
        int max = 0;
        for (Customer c : customers) {
            if (c.getId() > max) max = c.getId();
        }
        return max + 1;
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Customer c : customers) {
                pw.println(c.toFileString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromFile() {
        customers.clear();
        File f = new File(FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                customers.add(new Customer(Integer.parseInt(p[0]), p[1], p[2], p[3]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
    

