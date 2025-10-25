package Builder;

import java.util.Objects;
import Enums.ParkingSpotSize;
import Models.ParkingSpot;
import Models.Vehicle;

/**
 * Builder for ParkingSpot
 */
public class ParkingSpotBuilder {
    private ParkingSpotSize size = ParkingSpotSize.Medium; // default
    private Vehicle vehicle = null;                       // optional, sets spot occupied
    private boolean occupied = false;                     // if true, builder will attach vehicle (if provided)

    public static ParkingSpotBuilder aSpot() { return new ParkingSpotBuilder(); }

    public ParkingSpotBuilder withSize(ParkingSpotSize size) {
        if (size != null) this.size = size;
        return this;
    }

    /** Optionally attach a vehicle to mark spot occupied. */
    public ParkingSpotBuilder occupiedBy(Vehicle vehicle) {
        this.vehicle = Objects.requireNonNull(vehicle, "vehicle cannot be null for occupiedBy()");
        this.occupied = true;
        return this;
    }

    /** Mark explicitly whether spot should start occupied (vehicle must be set if true). */
    public ParkingSpotBuilder withOccupied(boolean occupied) {
        this.occupied = occupied;
        return this;
    }

    public ParkingSpot build() {
        // Basic validation
        Objects.requireNonNull(size, "size is required");

        ParkingSpot spot = new ParkingSpot(size);
        if (occupied) {
            if (vehicle == null) {
                throw new IllegalStateException("spot marked occupied but no vehicle provided");
            }
            spot.setVehicle(vehicle); // this sets occupied internally
        } else {
            // ensure not occupied
            spot.setIsOccupied(false);
        }
        return spot;
    }

    @Override
    public String toString() {
        return "ParkingSpotBuilder[size=" + size + ", occupied=" + occupied + "]";
    }
}
