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

        // Seeder has been used to Feed Test Data to maintain Clean Main Method
        // We can use Builders in Builder package to construct objects as well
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