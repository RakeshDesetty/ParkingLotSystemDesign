package DTO;

import Enums.VehicleType;
import Models.Vehicle;

public class VehicleDTO {
    private int vehicleId;
    private VehicleType vehicleType;

    //Constructor
    public VehicleDTO(Vehicle vehicle) {
        this.vehicleId = vehicle.getId();
        this.vehicleType = vehicle.getVehicleType();
    }

    //Getters and Setters
    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

}
