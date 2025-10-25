import Builder.ParkingFloorBuilder;
import Builder.ParkingLotBuilder;
import Builder.ParkingSpotBuilder;
import Builder.VehicleBuilder;
import Enums.ParkingSpotSize;
import Enums.VehicleType;
import Models.ParkingFloor;
import Models.ParkingSpot;
import ParkingLot.AddTestData;
import Models.Vehicle;
import ParkingLot.ParkingLot;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();

        ParkingSpot[] spots = AddTestData.seedSpots();
        ParkingFloor[] floors = AddTestData.seedFloors();

        AddTestData.seedSpotsAndFloors(lot, spots, floors);

        // Get all seeded vehicles
        Vehicle[] vehicles = AddTestData.seedVehicles();

        // Test parking entry/exit for all vehicles
        for (Vehicle vehicle : vehicles) {
            lot.getAllocationEntry(vehicle);
            lot.getAllocationExit(vehicle);
        }
    }
}