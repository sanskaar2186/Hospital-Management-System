import java.time.LocalDate;

public class Appointment {
    private int id;
    private Patient patient;
    private Doctor doctor;
    private LocalDate date;

    public Appointment(int id, Patient patient, Doctor doctor, LocalDate date) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    // Getters
    public int getId() { return id; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        return id + " | " + patient.getName() + " | " + doctor.getName() + " | " + date;
    }
}
