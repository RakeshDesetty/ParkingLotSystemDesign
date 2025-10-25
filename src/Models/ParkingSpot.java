package Models;

import Enums.ParkingSpotSize;

public class ParkingSpot {

    // Id Section
    private static int nextId = 1; // we will auto increment the id
    private int id;
    //vehicle Section
    private Vehicle vehicle;
    private ParkingSpotSize size;
    private boolean isOccupied;

    //Constructor
    public ParkingSpot(ParkingSpotSize size){
        this.id = nextId++;
        this.size = size;
        this.isOccupied = false;
    }


    //getters and Setters

    public int getId(){
        return id;
    }
    public ParkingSpotSize getSize(){
        return size;
    }

    public void setIsOccupied(boolean flag){
        isOccupied = flag;
    }

    public boolean getIsOccupied(){
        return isOccupied;
    }

    public void setVehicle(Vehicle vehicle){
        this.vehicle = vehicle;
        this.isOccupied = (this.vehicle == null); // so if this has vehicle assigning the flag
    }

    public Vehicle getVehicle(){
        return this.vehicle;
    }

    // we can override the string to print the details of the instantiated parking spot
    @Override
    public String toString(){
        return "Parking Spot: "+getId()+
                ", Size: "+getSize()+
                ", Occupied: "+(getIsOccupied() == false ? "No" : "Yes")+
                ", Vehicle: "+(getVehicle()==null ? "None" : getVehicle().toString());
    }
}
