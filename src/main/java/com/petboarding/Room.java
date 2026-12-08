/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.petboarding;

public class Room {
    private int roomNumber;
    private double pricePerDay;
    
    public Room(int roomNumber , double pricePerDay){
        this.roomNumber = roomNumber;
        this.pricePerDay = pricePerDay;
    }
    
    public int getRoomNumber(){
        return roomNumber;
        
    }
    public double getPricePerDay (){
        return pricePerDay;
    }
}
