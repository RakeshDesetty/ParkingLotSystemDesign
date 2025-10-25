package Builder;

import Models.Vehicle;
import Enums.VehicleType;

/**
 * Simple builder for Models.Vehicle
 */
public class VehicleBuilder {
    private String license = "UNKNOWN";
    private String model = "UNKNOWN";
    private VehicleType type = VehicleType.Bike;

    public static VehicleBuilder aVehicle() {
        return new VehicleBuilder();
    }

    public VehicleBuilder withLicense(String license) {
        if (license != null) this.license = license;
        return this;
    }

    public VehicleBuilder withModel(String model) {
        if (model != null) this.model = model;
        return this;
    }

    public VehicleBuilder withType(VehicleType type) {
        if (type != null) this.type = type;
        return this;
    }

    public Vehicle build() {
        return new Vehicle(license, model, type);
    }
}
