import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

/**
 * TriageSystem.java
 * Core logic for the ER triage system.
 * - waitingQueue: PriorityQueue (min-heap) ordered by PatientComparator
 * - patientLookup: HashMap for O(1) lookup by patient ID
 * - treatedLog: ArrayList that records the order patients were treated
 */
public class TriageSystem {

    private PriorityQueue<Patient> waitingQueue;
    private HashMap<String, Patient> patientLookup;
    private ArrayList<Patient> treatedLog;
    private long agingThreshold; // minutes before a patient gets bumped up

    // Constructor
    public TriageSystem(long agingThreshold) {
        this.waitingQueue = new PriorityQueue<>(new PatientComparator());
        this.patientLookup = new HashMap<>();
        this.treatedLog = new ArrayList<>();
        this.agingThreshold = agingThreshold;
    }

    // Admit a new patient into the waiting room - O(log n)
    public void admitPatient(Patient p) {
        if (p == null) {
            System.out.println("Cannot admit a null patient.");
            return;
        }
        // Reject duplicate IDs
        if (patientLookup.containsKey(p.getId())) {
            System.out.println("Patient " + p.getId() + " is already admitted.");
            return;
        }
        waitingQueue.offer(p); // heap bubbles the patient up to the right spot
        patientLookup.put(p.getId(), p);
    }

    // Remove and return the highest-priority patient - O(log n)
    public Patient treatNextPatient() {
        if (waitingQueue.isEmpty()) {
            return null; // nobody waiting
        }
        Patient next = waitingQueue.poll(); // heap bubbles down to fix order
        patientLookup.remove(next.getId());
        treatedLog.add(next);
        return next;
    }

    // Look at the next patient without removing them - O(1)
    public Patient peekNextPatient() {
        return waitingQueue.peek(); // returns null if empty
    }

    // Find a waiting patient by ID - O(1)
    public Patient findPatient(String id) {
        return patientLookup.get(id); // returns null if not found
    }

    // Aging rule: bump up priority for anyone waiting past the threshold - O(n log n)
    public void applyAging(long currentTime) {
        // Collect patients who need to be bumped up
        List<Patient> toUpdate = new ArrayList<>();
        for (Patient p : waitingQueue) {
            if (p.getWaitTime(currentTime) >= agingThreshold && p.getSeverity() > 1) {
                toUpdate.add(p);
            }
        }
        // Remove, update severity, and re-insert so the heap stays in order
        for (Patient p : toUpdate) {
            waitingQueue.remove(p);
            p.setSeverity(p.getSeverity() - 1);
            waitingQueue.offer(p);
        }
    }

    // Number of patients still waiting - O(1)
    public int getWaitingCount() {
        return waitingQueue.size();
    }

    // List of treated patients in the order they were treated
    public List<Patient> getTreatedLog() {
        return treatedLog;
    }

    // Check if the waiting room is empty - O(1)
    public boolean isEmpty() {
        return waitingQueue.isEmpty();
    }
}
