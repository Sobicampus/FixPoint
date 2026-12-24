package fixpoint;

import java.util.List;

/** One booking, covering one or more devices. */
public class RepairJob {
    private final int jobNumber;
    private final Customer customer;
    private final List<Device> devices;
    private JobStatus status = JobStatus.RECEIVED;

    public RepairJob(int jobNumber, Customer customer, List<Device> devices) {
        this.jobNumber = jobNumber;
        this.customer = customer;
        this.devices = devices;
    }

    public int getJobNumber() { return jobNumber; }
    public Customer getCustomer() { return customer; }
    public List<Device> getDevices() { return devices; }
    public JobStatus getStatus() { return status; }
    public void setStatus(JobStatus status) { this.status = status; }
}