/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carwash;

/**
 *
 * @author zbook
 */
public class Customer extends Person {
    private int id;
    private String address;
    public Customer(int id,String name,String phone,String addres){
        super(name,phone);
        this.id=id;
        this.address=address;
        
    }
    public int getId(){
        return id;
    }
    public String getAddress(){
        return address;
    }
    public void setAddress(String address){
        this.address=address;
       
    }
    @Override
    public String display(){
        return "Customer#" + id + ":" +super.display();
    }
           public String tiFileString() {
               return id +"," + getName() +"," +getPhone()+"," +address;
           }
public String toFileString() {
        return id + "," + getName() + "," + getPhone() + "," + address;
    }

    void setPhone(String phone) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    

    
}
