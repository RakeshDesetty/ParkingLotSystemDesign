package Behaviours;

import Models.ParkingFloor;
import Models.ParkingSpot;

import java.util.Collection;

public interface IFloor {
    public void setFloor(int floor);
    public ParkingFloor getFloor();
    public int getFloorId();
    public boolean getIsParkingSpotsAvailable();
    Collection<ParkingSpot> getParkingSpots();
    public void addSpot(ParkingSpot parkingSpot);
    public void removeSpot(int spotId);

    public boolean isActive();
    public void setActive(boolean flag);
}
