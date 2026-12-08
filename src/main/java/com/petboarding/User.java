/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.petboarding;

abstract public class User{
    String name;
    
    public User(String name){
        this.name =name;
}
    abstract public void showMenu();
}