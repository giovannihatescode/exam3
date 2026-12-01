public class Patient implements Comparable<Patient> {

    private int id;
    private String name;
    private int severity;
    private long arrivalOrder;

    // Constructor
    public Patient(int id, String name, int severity, long arrivalOrder) {
        this.id = id;
        this.name = name;
        this.severity = severity;
        this.arrivalOrder = arrivalOrder;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSeverity() {
        return severity;
    }

    public long getArrivalOrder() {
        return arrivalOrder;
    }

    // Compare patients based on medical priority
    @Override
    public int compareTo(Patient other) {
        if (this.severity != other.severity) {
            return Integer.compare(this.severity, other.severity);
        }

        // If severity is equal, treat whoever arrived first
        return Long.compare(this.arrivalOrder, other.arrivalOrder);
    }

    // Display patient information
    @Override
    public String toString() {
        return "Patient ID: " + id
                + ", Name: " + name
                + ", Severity: " + severity
                + ", Arrival Order: " + arrivalOrder;
    }
}