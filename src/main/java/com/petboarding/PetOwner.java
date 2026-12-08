/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.petboarding;

public class PetOwner {
    private int ownerId;
    private String name;
    private String contact;
    
    public PetOwner (int ownerId, String name,String contact ){
        this.ownerId= ownerId;
        this.name= name;
        this.contact= contact;
}
    public int getOwnerId(){
        return ownerId;
    }
    public String getName(){
        return name;
    }
    public String getContact(){
        return contact;
    }

   
}