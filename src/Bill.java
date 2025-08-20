public class Bill {
    private int id;
    private Patient patient;
    private double amount;

    public Bill(int id, Patient patient, double amount) {
        this.id = id;
        this.patient = patient;
        this.amount = amount;
    }

    // Getters
    public int getId() { return id; }
    public Patient getPatient() { return patient; }
    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return id + " | " + patient.getName() + " | " + amount;
    }
}
