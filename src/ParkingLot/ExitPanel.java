package ParkingLot;

import Behaviours.IExitPanel;
import DTO.VehicleDTO;

public class ExitPanel implements IExitPanel {

    private VehicleDTO _vehicle;


    public ExitPanel(VehicleDTO vehicle) {
        _vehicle = vehicle;
    }

    @Override
    public void checkExit() {

    }
}
