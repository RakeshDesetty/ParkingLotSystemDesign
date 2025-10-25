package Models;

import Behaviours.IVehicle;
import Enums.VehicleType;

public class Vehicle implements IVehicle {
    private static int nextId = 1;
    private int id;
    private String license;
    private String model;

    private VehicleType type;
    private boolean isParked;

    // Constructor
    public Vehicle(String license, String model, VehicleType type){
        this.id = nextId++;
        this.license = license;
        this.model = model;
        setVehicleType(type);
    }

    public int getId() {
        return id;
    }

    @Override
    public void setVehicleType(VehicleType vehicleType) {
        this.type = vehicleType;
    }

    @Override
    public VehicleType getVehicleType() {
        return  type;
    }

    public void setIsParked(boolean flag){
        this.isParked = flag;
    }

    public boolean getIsParked(){
        return isParked;
    }
}
