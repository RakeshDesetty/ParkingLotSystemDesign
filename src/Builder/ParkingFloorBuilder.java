package Builder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import Models.ParkingFloor;
import Models.ParkingSpot;

/**
 * Builder for ParkingFloor
 */
public class ParkingFloorBuilder {
    private int floorId = 1;               // default
    private final List<ParkingSpot> spots = new ArrayList<>();

    public static ParkingFloorBuilder aFloor() { return new ParkingFloorBuilder(); }

    public ParkingFloorBuilder withId(int id) {
        if (id <= 0) throw new IllegalArgumentException("floor id must be > 0");
        this.floorId = id;
        return this;
    }

    public ParkingFloorBuilder addSpot(ParkingSpot s) {
        Objects.requireNonNull(s, "parking spot cannot be null");
        spots.add(s);
        return this;
    }

    public ParkingFloorBuilder addSpots(Collection<ParkingSpot> collection) {
        if (collection != null) {
            for (ParkingSpot s : collection) {
                addSpot(s);
            }
        }
        return this;
    }

    /** Convenience: add N empty spots using a supplier-ish approach (caller supplies sample spot) */
    public ParkingFloorBuilder addCopiesOfSpot(ParkingSpot sample, int count) {
        Objects.requireNonNull(sample, "sample spot cannot be null");
        if (count <= 0) return this;
        for (int i = 0; i < count; i++) {
            // create new spot with same size
            ParkingSpot newSpot = new ParkingSpot(sample.getSize());
            spots.add(newSpot);
        }
        return this;
    }

    public ParkingFloor build() {
        ParkingFloor floor = new ParkingFloor();
        // add spots
        for (ParkingSpot s : spots) {
            floor.addSpot(s);
        }
        return floor;
    }

    @Override
    public String toString() {
        return "ParkingFloorBuilder[id=" + floorId + ", spots=" + spots.size() + "]";
    }
}
