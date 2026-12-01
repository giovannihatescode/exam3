import java.util.PriorityQueue;
import java.util.HashMap;
import java.util.ArrayList;

public class TriageQueue {

    private PriorityQueue<Patient> queue = new PriorityQueue<>();
    private HashMap<Integer, Patient> patients = new HashMap<>();
    private ArrayList<Patient> history = new ArrayList<>();
    private long arrivalOrder = 0;

    // Register a new patient
    public void addPatient(int id, String name, int severity) {
        if (patients.containsKey(id)) {
            System.out.println("Patient already exists.");
            return;
        }

        if (severity < 1 || severity > 5) {
            System.out.println("Invalid severity level.");
            return;
        }

        Patient patient = new Patient(id, name, severity, arrivalOrder++);

        queue.offer(patient);
        patients.put(id, patient);
    }

    // View the next patient without removing them
    public Patient nextPatient() {
        return queue.peek();
    }

    // Treat and remove the highest-priority patient
    public Patient treatPatient() {
        Patient patient = queue.poll();

        if (patient != null) {
            patients.remove(patient.getId());
            history.add(patient);
        }

        return patient;
    }

    // Search for a patient by ID
    public Patient findPatient(int id) {
        return patients.get(id);
    }

    // Remove a patient from the waiting queue
    public boolean removePatient(int id) {
        Patient patient = patients.remove(id);

        if (patient == null) {
            return false;
        }

        return queue.remove(patient);
    }

    // Display patients in priority order
    public void displayQueue() {
        PriorityQueue<Patient> copy = new PriorityQueue<>(queue);

        while (!copy.isEmpty()) {
            System.out.println(copy.poll());
        }
    }

    // Display previously treated patients
    public void displayHistory() {
        for (Patient patient : history) {
            System.out.println(patient);
        }
    }

    // Return the number of waiting patients
    public int size() {
        return queue.size();
    }

    // Check whether the queue is empty
    public boolean isEmpty() {
        return queue.isEmpty();
    }
}