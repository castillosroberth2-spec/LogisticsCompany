
package ec.edu.espoch.logisticscompany;

public class Vehicle {
    
    public String internalCode;
    public String licensePlate;  
    public double batteryLevel;
    public double loadCapacity;
    public boolean operatingCondition;

    public Vehicle(String internalCode, String licensePlate, double batteryLevel, double loadCapacity, boolean operatingCondition) {
        this.internalCode = internalCode;
        this.licensePlate = licensePlate;
        this.batteryLevel = batteryLevel;
        this.loadCapacity = loadCapacity;
        this.operatingCondition = operatingCondition;
    }
    
    
    
    public int startVehicle(){
         
        return 0;
        
        
    }
    
    public void stopVehicle(){
        
    }
    
    public void  assignDriver(){
        
    }
    
    public void  levelBattery(){
        
    }
    public void checkStateVehicle(){
        
    }
    
}
