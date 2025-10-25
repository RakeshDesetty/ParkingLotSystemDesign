package ParkingLot;

import AllocationStrategy.AllocationStrategy;
import Behaviours.IEntryPanel;
import DTO.VehicleDTO;
import Models.ParkingFloor;

public class EntryPanel implements IEntryPanel {

    //Entry panel should have an Allocation Strategy
    private VehicleDTO _vehicle;


    public EntryPanel(VehicleDTO vehicle) {
        _vehicle = vehicle;
    }
    @Override
    public int getVehicleId() {
        return _vehicle.getVehicleId();
    }
}
