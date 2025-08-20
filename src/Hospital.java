import java.util.*;
import java.time.LocalDate;

public class Hospital {
    private List<Patient> patients = new ArrayList<>();
    private List<Doctor> doctors = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();
    private List<Bill> bills = new ArrayList<>();

    private int patientIdCounter = 1;
    private int doctorIdCounter = 1;
    private int appointmentIdCounter = 1;
    private int billIdCounter = 1;

    // -------------------- PATIENT METHODS --------------------
    public void addPatient(String name, int age, String disease) {
        Patient p = new Patient(patientIdCounter++, name, age, disease);
        patients.add(p);
    }

    public void updatePatient(int id, String name, int age, String disease) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                p.setName(name);
                p.setAge(age);
                p.setDisease(disease);
                break;
            }
        }
    }

    public void deletePatient(int id) {
        patients.removeIf(p -> p.getId() == id);
    }

    public List<Patient> searchPatientsByName(String name) {
        List<Patient> result = new ArrayList<>();
        for (Patient p : patients) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Patient> getAllPatients() { return patients; }

    // -------------------- DOCTOR METHODS --------------------
    public void addDoctor(String name, String specialization) {
        Doctor d = new Doctor(doctorIdCounter++, name, specialization);
        doctors.add(d);
    }

    public void updateDoctor(int id, String name, String specialization) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                d.setName(name);
                d.setSpecialization(specialization);
                break;
            }
        }
    }

    public void deleteDoctor(int id) {
        doctors.removeIf(d -> d.getId() == id);
    }

    public List<Doctor> searchDoctorsByName(String name) {
        List<Doctor> result = new ArrayList<>();
        for (Doctor d : doctors) {
            if (d.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(d);
            }
        }
        return result;
    }

    public List<Doctor> getAllDoctors() { return doctors; }

    // -------------------- APPOINTMENT METHODS --------------------
    public void addAppointment(int patientId, int doctorId, String date) {
        Patient p = patients.stream().filter(x -> x.getId() == patientId).findFirst().orElse(null);
        Doctor d = doctors.stream().filter(x -> x.getId() == doctorId).findFirst().orElse(null);
        if (p != null && d != null) {
            appointments.add(new Appointment(appointmentIdCounter++, p, d, LocalDate.parse(date)));
        }
    }

    public List<Appointment> getAllAppointments() { return appointments; }

    // -------------------- BILL METHODS --------------------
    public void generateBill(int patientId, double amount) {
        Patient p = patients.stream().filter(x -> x.getId() == patientId).findFirst().orElse(null);
        if (p != null) bills.add(new Bill(billIdCounter++, p, amount));
    }

    public List<Bill> getAllBills() { return bills; }
}
