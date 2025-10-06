/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casilproioblem1;

/**
 *
 * @author User
 */
public class Car {
    public class Vehicle {
    private String brand;
    private String model;
    protected boolean hasEngine;
    
    public Vehicle(String brand, String model, boolean hasEngine) {
        this.brand = brand;
        this.model = model;
        this.hasEngine = hasEngine;
    }   
        //getters and setters
     public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public boolean hasEngine() {
        return hasEngine;
    }

    public void setHasEngine(boolean hasEngine) {
        this.hasEngine = hasEngine;
    }
}
    }


