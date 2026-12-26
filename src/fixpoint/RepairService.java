package fixpoint;

public class RepairService {
    private String name;
    private int charge;          // LKR
    private int estimatedDays;

    public RepairService(String name, int charge, int estimatedDays) {
        this.name = name;
        this.charge = charge;
        this.estimatedDays = estimatedDays;
    }

    public String getName() {
        return name;
    }

    public int getCharge() {
        return charge;
    }

    public int getEstimatedDays() {
        return estimatedDays;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCharge(int charge) {
        this.charge = charge;
    }

    public void setEstimatedDays(int days) {
        this.estimatedDays = days;
    }

    @Override
    public String toString() {
        String unit = (estimatedDays == 1) ? "day" : "days";
        return name + " - LKR " + charge + " (" + estimatedDays + " " + unit + ")";
    }
}

