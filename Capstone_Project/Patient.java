/**
 * Patient.java
 * Represents one patient in the ER waiting room.
 * Severity: 1 = Critical ... 5 = Mild
 */
public class Patient {

    private String id;
    private String name;
    private int severity;
    private long arrivalTime; // in minutes

    // Constructor
    public Patient(String id, String name, int severity, long arrivalTime) {
        if (severity < 1 || severity > 5) {
            throw new IllegalArgumentException("Severity must be between 1 and 5.");
        }
        this.id = id;
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSeverity() {
        return severity;
    }

    public long getArrivalTime() {
        return arrivalTime;
    }

    // Setter (used by the aging rule to bump priority)
    public void setSeverity(int severity) {
        if (severity < 1 || severity > 5) {
            throw new IllegalArgumentException("Severity must be between 1 and 5.");
        }
        this.severity = severity;
    }

    // How long the patient has been waiting
    public long getWaitTime(long currentTime) {
        return currentTime - arrivalTime;
    }

    @Override
    public String toString() {
        return "Patient[ID=" + id + ", Name=" + name
                + ", Severity=" + severity + ", Arrived=" + arrivalTime + " min]";
    }
}
