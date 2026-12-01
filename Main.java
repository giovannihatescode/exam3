public class Main {

    public static void main(String[] args) {

        TriageQueue triage = new TriageQueue();

        // Register patients with different severity levels
        triage.addPatient(101, "John", 4);
        triage.addPatient(102, "Maria", 1);
        triage.addPatient(103, "David", 3);
        triage.addPatient(104, "Alex", 1);
        triage.addPatient(105, "Sarah", 2);

        // Display patients in priority order
        System.out.println("Waiting Patients:");
        triage.displayQueue();

        // View the highest-priority patient
        System.out.println("\nNext Patient:");
        System.out.println(triage.nextPatient());

        // Treat the highest-priority patient
        System.out.println("\nTreating Patient:");
        System.out.println(triage.treatPatient());

        // Search for a patient
        System.out.println("\nSearching for Patient 103:");
        System.out.println(triage.findPatient(103));

        // Remove a patient
        System.out.println("\nRemoving Patient 101:");
        System.out.println(triage.removePatient(101));

        // Display remaining 
        System.out.println("\nRemaining Patients:");
        triage.displayQueue();

        // Display treatment history
        System.out.println("\nTreatment History:");
        triage.displayHistory();

        // Display number of waiting 
        System.out.println("\nPatients Waiting: " + triage.size());
    }
}