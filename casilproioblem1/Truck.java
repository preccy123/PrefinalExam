/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casilproioblem1;

/**
 *
 * @author User
 */
public class Truck {
    private int max_load;
    
    //Constructor
    public Truck(int max_load, String brand, String model, bolean hasEngine ){
        super(brand, model, hasEngine);
        this.max_load = max_load;
        
    }
    
    //Getter and Setter
    public int getMax_load(){
        return max_load;
    }
    
    public void setMax_load(int max_load){
        this.max_load = max_load;
        
    }
 //overriden Methods
    public void start_engine(boolean hasEngine){

        if (!hasEngine){
    }

    
        }
    }
    

