/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.petboarding;

public class Pet {
    private String petId;
    private String name;
    private String type;
    private PetOwner owner;
    
    public Pet(String petId, String name,String type,PetOwner owner){
        this.petId=petId;
        this.name= name;
        this.type = type;
        this.owner= owner;
        
    }
    public String getPetId(){
        return petId;
    }
    
    public String getName(){
        return name;
    }
    public String getType(){
        return type;
    }
    
    public PetOwner getOwner() {
         return owner;
}
    
}
