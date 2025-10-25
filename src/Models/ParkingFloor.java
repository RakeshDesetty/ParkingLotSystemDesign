package Models;

import Behaviours.IFloor;

import java.util.Collection;
import java.util.HashMap;

public class ParkingFloor implements IFloor {
    private static int nextId = 0;
    private int floorId;
    private boolean isActive;
    private boolean isParkingSpotsAvailable;

    // Parking Floor has a *Many* Parking Spots --> Composition
    private HashMap<Integer, ParkingSpot> _parkingSpots = new  HashMap<>();

    // Parking Floor has Lot-of Vehicles
    private int vehiclesInFloor;


    public ParkingFloor() {
        this.floorId = nextId++;
        this.isActive = true;
    }

    public void addSpot(ParkingSpot parkingSpot) {
        if(parkingSpot == null) return;
        _parkingSpots.put(parkingSpot.getId(), parkingSpot);
        setIsParkingSpotsAvailable();
    }

    public void removeSpot(int spotId) {
        if(spotId < 0) return;
        _parkingSpots.remove(spotId);
        setIsParkingSpotsAvailable();
    }

    public void setParkingSpots(Collection<ParkingSpot> parkingSpots) {
        if(parkingSpots == null) return;
        // we will iterate over all spots and store them in a HashMap for faster access
        for(var parkingSpot : parkingSpots) {
            _parkingSpots.put(parkingSpot.getId(), parkingSpot);
        }
    }

    public void setIsParkingSpotsAvailable() {
        isParkingSpotsAvailable = getAvailableParkingSpots()>0;
    }

    public boolean getIsParkingSpotsAvailable() {
        return isParkingSpotsAvailable;
    }

    @Override
    public int getFloorId() {
        return floorId;
    }

    @Override
    public void setFloor(int floor) {
        this.floorId = floor;
    }

    @Override
    public ParkingFloor getFloor() {
        return this;
    }


    @Override
    public boolean isActive() {
        return isActive;
    }

    @Override
    public void setActive(boolean flag) {
        this.isActive = flag;
    }

    public int getTotalVehiclesOfThisFloor() {
        int count = 0;
        for (var parkingSpot : _parkingSpots.values()) {
            if (parkingSpot.getIsOccupied()) {
                count++;
            }
        }
        this.vehiclesInFloor = count;
        return count;
    }

    public int getAvailableParkingSpots() {
        if (_parkingSpots == null || _parkingSpots.isEmpty()) return 0;
        int occupied = getTotalVehiclesOfThisFloor();
        // compute occupied fresh to avoid stale cached value
        int available = _parkingSpots.size() - occupied;
        return Math.max(available, 0);
    }

    //
    @Override
    public Collection<ParkingSpot> getParkingSpots() {
        return _parkingSpots.values();
    }
    // optional getter for cached value
    public int getVehiclesInFloor() {
        return vehiclesInFloor;
    }
}
