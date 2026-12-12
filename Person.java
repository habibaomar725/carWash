/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carwash;

/**
 *
 * @author zbook
 */
public class Person {
    private String name;
    private String phone;
    public Person(String name,String phone){
        setName(name);
        setPhon(phone);
        
        
    }
    public String getName(){
        return name;
    }
    public String getPhone(){
        return phone;
    }
    public void setName(String name){
        if (name==null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Name cannont be empty");
                
        }
        this.name=name.trim();
       
        
    }
    public void setPhon(String phon){
        if (phon==null || !phon.matches("\\d{11}")){
            throw new IllegalArgumentException("phone must be 11 digits");
        }
        this.phone=phone;
    
    } 
   public String display(){
       return name +"-" + phone;
      
   }
       
   }

