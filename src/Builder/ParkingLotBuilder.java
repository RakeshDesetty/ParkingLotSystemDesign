package Builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import Behaviours.IFloor;
import ParkingLot.ParkingLot;
import Behaviours.IEntryPanel;
import Behaviours.IExitPanel;

/**
 * Builder for ParkingLot (keeps it simple)
 */
public class ParkingLotBuilder {
    private final List<IFloor> floors = new ArrayList<>();
    private IEntryPanel entryPanel = null;
    private IExitPanel exitPanel = null;

    public static ParkingLotBuilder aParkingLot() { return new ParkingLotBuilder(); }

    public ParkingLotBuilder addFloor(IFloor floor) {
        Objects.requireNonNull(floor, "floor cannot be null");
        floors.add(floor);
        return this;
    }

    public ParkingLotBuilder addFloors(List<IFloor> list) {
        if (list != null) {
            for (IFloor f : list) addFloor(f);
        }
        return this;
    }

    public ParkingLotBuilder withEntryPanel(IEntryPanel panel) { this.entryPanel = panel; return this; }
    public ParkingLotBuilder withExitPanel(IExitPanel panel) { this.exitPanel = panel; return this; }


    public ParkingLot build() {
        ParkingLot lot = new ParkingLot();
        for (IFloor f : floors) lot.addFloor(f);
        if (entryPanel != null) lot.setEntryPanel(entryPanel);
        if (exitPanel != null) lot.setExitPanel(exitPanel);
        return lot;
    }

    @Override
    public String toString() {
        return "ParkingLotBuilder[floors=" + floors.size() + "]";
    }
}
