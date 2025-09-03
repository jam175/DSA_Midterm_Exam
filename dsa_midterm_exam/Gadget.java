/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Gadget {
    String name;
    String brand;
    double prize;
    int batteryLife;
    
    //Constructor
    public Gadget(String name, String brand, double prize, int batteryLife){
        this.name = name;
        this.brand = brand;
        this.prize = prize;
        this.batteryLife = batteryLife;
    }
    
    public void displayInfo(){
        System.out.println("Gadget name: " + name);
        System.out.println("Gadget brand: " + brand);
        System.out.println("Gadget prize: " + prize);
        System.out.println("Gadget batteryLife: " + batteryLife);
    }
    
    public static void main(String[] args){
        //Create an array to hold one Gadget Object
        Gadget[] gadgets = new Gadget[1];
        //Intitials the Gadget Object
        Gadgets[0] = new Gadget("SmartWatch x", "TecNova", 149.99, 24);
        
        Gadgets[0].displayInfo();
        
    }
}

