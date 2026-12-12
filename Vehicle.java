/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carwash;

/**
 *
 * @author zbook
 */
public class Vehicle {
     private String plateNumber;
     private String color;
     private String model;
     private int ownerId;
     public Vehicle(String plateNumber,String model, String color,int ownerId){
         if (plateNumber ==null || plateNumber.trim().isEmpty()){
             throw new IllegalArgumentException("Plate number cannont be empty");
         }
         this.plateNumber =plateNumber.trim();
         this.model=model;
         this.color=color;
         this.ownerId=ownerId;
     } 
     public String getPlateNumber(){
         return plateNumber;
         
     }
     public String getModel(){
         return model;
     }
     public String getColor(){
         return color;
     }
     public int getOwnerId(){
         return ownerId;
     }
    public void setModel(String model){
        this.model=model;
    }
    public void setColor(String color){
        this.color=color;
    }
    public String toFileString(){
        return plateNumber + "," +model +"," + color +"," +ownerId;
    }
}
