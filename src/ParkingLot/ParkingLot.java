package ParkingLot;

import Behaviours.IEntryPanel;
import Behaviours.IExitPanel;
import Behaviours.IFloor;
import DTO.VehicleDTO;
import Enums.ParkingSpotSize;
import Enums.VehicleType;
import Models.ParkingSpot;
import Models.Vehicle;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ParkingLot {
    // store interface references so we can be generic
    private final List<IFloor> parkingFloors = new ArrayList<>();

    // DTOs to pass just required information rather than everything
    private VehicleDTO vehicleDTO;


    // panels should be interfaces in Behaviours (not concrete classes)
    private IEntryPanel entryPanel;
    private IExitPanel exitPanel;


    public ParkingLot() {

    }

    public ParkingLot(IEntryPanel entryPanel, IExitPanel exitPanel) {
        // empty
        this.entryPanel = entryPanel;
        this.exitPanel = exitPanel;
    }

    public ParkingLot(IFloor initialFloor) {
        if (initialFloor != null) addFloor(initialFloor);
    }

    public void setEntryPanel(IEntryPanel panel) { this.entryPanel = panel; }
    public void setExitPanel(IExitPanel panel) { this.exitPanel = panel; }


    // add floor (by IFloor)
    public void addFloor(IFloor floor) {
        if (floor == null) {
            System.out.println("ParkingLot addFloor: parkingFloor is null");
            return;
        }
        parkingFloors.add(floor);
        System.out.println("Parking Floor has been added: " + floor.getFloorId());
    }

    //Add Spot
    public void addSpot(IFloor floor, ParkingSpot parkingSpot) {
        if (floor == null) {
            System.out.println("ParkingLot addFloor: parkingFloor is null");
            return;
        }
        parkingFloors.get(floor.getFloorId()).addSpot(parkingSpot);
        System.out.println("Parking Spot has been added: " + floor.getFloorId());
    }

    //Remove Spot
    public void removeSpot(IFloor floor, ParkingSpot parkingSpot) {
        if (floor == null) {
            System.out.println("ParkingLot addFloor: parkingFloor is null");
            return;
        }
        parkingFloors.get(floor.getFloorId()).removeSpot(parkingSpot.getId());
        System.out.println("Parking Spot has been Removed: " + floor.getFloorId());
    }

    // remove by object
    public void removeFloor(IFloor floor) {
        if (floor == null) return;
        parkingFloors.remove(floor);
        System.out.println("Parking Floor has been removed: " + floor.getFloorId());
    }

    // set a floor to maintenance by floorId (search)
    public void setFloorMaintenance(int floorId) {
        Optional<IFloor> opt = parkingFloors.stream().filter(f -> f.getFloorId() == floorId).findFirst();
        if (opt.isPresent()) {
            opt.get().setActive(false);
            System.out.println("Parking Floor has been set to maintenance: " + floorId);
        } else {
            System.out.println("Floor not found: " + floorId);
        }
    }

    // bulk add floors (accept IFloor list)
    public void setParkingFloors(List<IFloor> floors) {
        if (floors == null) return;
        for (var f : floors) if (f != null) parkingFloors.add(f);
    }


    // helper: expose read-only floors
    public List<IFloor> getParkingFloors() {
        return List.copyOf(parkingFloors);
    }

    // Getting Allocation
    public void getAllocationEntry(Vehicle vehicle) {
        if (vehicle == null) return;
        vehicleDTO = new VehicleDTO(vehicle);
        for(var floor : parkingFloors) {
            if(!floor.isActive() && !floor.getIsParkingSpotsAvailable()) continue;
            for (var spot : floor.getParkingSpots()) {
                if(vehicleDTO.getVehicleType() == VehicleType.Bike){
                    if(spot.getSize() == ParkingSpotSize.Small && !spot.getIsOccupied() && !vehicle.getIsParked()){
                        spot.setVehicle(vehicle);
                        spot.setIsOccupied(true);
                        vehicle.setIsParked(true);
                        System.out.println("Vehicle: "+vehicle.getVehicleType()+" is Parked");
                    }
                }
                else if(vehicleDTO.getVehicleType() == VehicleType.Car){
                    if(spot.getSize() == ParkingSpotSize.Medium && !spot.getIsOccupied() && !vehicle.getIsParked()){
                        spot.setVehicle(vehicle);
                        spot.setIsOccupied(true);
                        vehicle.setIsParked(true);
                        System.out.println("Vehicle: "+vehicle.getVehicleType()+" is Parked");
                    }
                }
                else{
                    if(spot.getSize() == ParkingSpotSize.Large && !spot.getIsOccupied() && !vehicle.getIsParked()){
                        spot.setVehicle(vehicle);
                        spot.setIsOccupied(true);
                        vehicle.setIsParked(true);
                        System.out.println("Vehicle: "+vehicle.getVehicleType()+" is Parked");
                    }
                }
            }
        }
    }

    //Get checkedout
    public void getAllocationExit(Vehicle vehicle) {
        if(vehicle == null) return;
        if(!vehicle.getIsParked()){
            System.out.println("Vehicle hasn't been parked to check out");
            return;
        }
        for(var floor : parkingFloors) {
            if(!floor.isActive()) continue;
            for (var spot : floor.getParkingSpots()) {
                if(spot.getVehicle() == vehicle && spot.getIsOccupied() && vehicle.getIsParked()){
                    spot.setIsOccupied(false);
                    vehicle.setIsParked(false);
                    System.out.println("Vehicle has been checked out");
                }
            }
        }
    }
}
