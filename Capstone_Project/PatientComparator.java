import java.util.Comparator;

/**
 * PatientComparator.java
 * Orders patients for the PriorityQueue (min-heap).
 * 1. Lower severity number goes first (1 = Critical).
 * 2. If severity is tied, the patient who arrived earlier goes first.
 */
public class PatientComparator implements Comparator<Patient> {

    @Override
    public int compare(Patient a, Patient b) {
        // Compare by severity first
        if (a.getSeverity() != b.getSeverity()) {
            return Integer.compare(a.getSeverity(), b.getSeverity());
        }
        // Tie-breaker: earlier arrival time first
        return Long.compare(a.getArrivalTime(), b.getArrivalTime());
    }
}
