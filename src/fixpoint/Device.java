package fixpoint;

import java.util.ArrayList;
import java.util.List;

/** A device and the services chosen for it. */
public class Device {
    private final String model;
    private final List<RepairService> services = new ArrayList<>();

    public Device(String model) { this.model = model; }

    public String getModel() { return model; }
    public List<RepairService> getServices() { return services; }
}