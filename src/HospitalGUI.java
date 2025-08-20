import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HospitalGUI extends JFrame {
    private Hospital hospital;

    // Tables
    private JTable patientTable, doctorTable, appointmentTable, billTable;
    private DefaultTableModel patientTableModel, doctorTableModel, appointmentTableModel, billTableModel;

    // Combo boxes (class-level for cross-access)
    private JComboBox<Patient> patientCombo;
    private JComboBox<Doctor> doctorCombo;
    private JComboBox<Patient> billPatientCombo;

    public HospitalGUI(Hospital hospital) {
        this.hospital = hospital;

        setTitle("Hospital Management System");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Patients", createPatientPanel());
        tabbedPane.addTab("Doctors", createDoctorPanel());
        tabbedPane.addTab("Appointments", createAppointmentPanel());
        tabbedPane.addTab("Billing", createBillPanel());

        add(tabbedPane, BorderLayout.CENTER);
        setVisible(true);
    }

    // -------------------- PATIENT PANEL --------------------
    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {"ID", "Name", "Age", "Disease"};
        patientTableModel = new DefaultTableModel(columns,0);
        patientTable = new JTable(patientTableModel);
        panel.add(new JScrollPane(patientTable), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new FlowLayout());
        JTextField nameField = new JTextField(10);
        JTextField ageField = new JTextField(3);
        JTextField diseaseField = new JTextField(10);
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton searchBtn = new JButton("Search");

        formPanel.add(new JLabel("Name:")); formPanel.add(nameField);
        formPanel.add(new JLabel("Age:")); formPanel.add(ageField);
        formPanel.add(new JLabel("Disease:")); formPanel.add(diseaseField);
        formPanel.add(addBtn); formPanel.add(updateBtn); formPanel.add(deleteBtn); formPanel.add(searchBtn);

        panel.add(formPanel, BorderLayout.NORTH);

        // Button Actions
        addBtn.addActionListener(e -> {
            hospital.addPatient(nameField.getText(), Integer.parseInt(ageField.getText()), diseaseField.getText());
            refreshPatientTable();
            refreshAppointmentCombos(); // update appointment dropdowns
            refreshBillPatientCombo();  // update billing dropdown
            clearFields(nameField, ageField, diseaseField);
        });

        updateBtn.addActionListener(e -> {
            int row = patientTable.getSelectedRow();
            if(row >= 0){
                int id = (int) patientTableModel.getValueAt(row,0);
                hospital.updatePatient(id, nameField.getText(), Integer.parseInt(ageField.getText()), diseaseField.getText());
                refreshPatientTable();

                // ✅ Refresh combo boxes so updated name is reflected
                refreshAppointmentCombos();
                refreshBillPatientCombo();

                clearFields(nameField, ageField, diseaseField);
            }
        });


        deleteBtn.addActionListener(e -> {
            int row = patientTable.getSelectedRow();
            if(row>=0){
                int id = (int) patientTableModel.getValueAt(row,0);
                hospital.deletePatient(id);
                refreshPatientTable();
                refreshAppointmentCombos();
                refreshBillPatientCombo();
            }
        });

        searchBtn.addActionListener(e -> {
            String name = nameField.getText();
            if(!name.isEmpty()) refreshPatientTable(hospital.searchPatientsByName(name));
            else refreshPatientTable();
        });

        refreshPatientTable();
        return panel;
    }

    private void refreshPatientTable() { refreshPatientTable(hospital.getAllPatients()); }
    private void refreshPatientTable(List<Patient> list){
        patientTableModel.setRowCount(0);
        for(Patient p:list) patientTableModel.addRow(new Object[]{p.getId(),p.getName(),p.getAge(),p.getDisease()});
    }

    // -------------------- DOCTOR PANEL --------------------
    private JPanel createDoctorPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {"ID", "Name", "Specialization"};
        doctorTableModel = new DefaultTableModel(columns,0);
        doctorTable = new JTable(doctorTableModel);
        panel.add(new JScrollPane(doctorTable), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new FlowLayout());
        JTextField nameField = new JTextField(10);
        JTextField specField = new JTextField(10);
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton searchBtn = new JButton("Search");

        formPanel.add(new JLabel("Name:")); formPanel.add(nameField);
        formPanel.add(new JLabel("Specialization:")); formPanel.add(specField);
        formPanel.add(addBtn); formPanel.add(updateBtn); formPanel.add(deleteBtn); formPanel.add(searchBtn);

        panel.add(formPanel, BorderLayout.NORTH);

        addBtn.addActionListener(e -> {
            hospital.addDoctor(nameField.getText(),specField.getText());
            refreshDoctorTable();
            refreshAppointmentCombos(); // update doctor dropdown
            clearFields(nameField,specField);
        });

        updateBtn.addActionListener(e -> {
            int row = doctorTable.getSelectedRow();
            if(row >= 0){
                int id = (int) doctorTableModel.getValueAt(row,0);
                hospital.updateDoctor(id, nameField.getText(), specField.getText());
                refreshDoctorTable();

                // ✅ Refresh appointment combo box for updated doctor
                refreshAppointmentCombos();

                clearFields(nameField, specField);
            }
        });


        deleteBtn.addActionListener(e -> {
            int r=doctorTable.getSelectedRow();
            if(r>=0){
                int id=(int)doctorTableModel.getValueAt(r,0);
                hospital.deleteDoctor(id);
                refreshDoctorTable();
                refreshAppointmentCombos();
            }
        });

        searchBtn.addActionListener(e -> {
            String name=nameField.getText();
            if(!name.isEmpty()) refreshDoctorTable(hospital.searchDoctorsByName(name));
            else refreshDoctorTable();
        });

        refreshDoctorTable();
        return panel;
    }

    private void refreshDoctorTable(){ refreshDoctorTable(hospital.getAllDoctors()); }
    private void refreshDoctorTable(List<Doctor> list){
        doctorTableModel.setRowCount(0);
        for(Doctor d:list) doctorTableModel.addRow(new Object[]{d.getId(),d.getName(),d.getSpecialization()});
    }

    // -------------------- APPOINTMENT PANEL --------------------
    private JPanel createAppointmentPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {"ID", "Patient", "Doctor", "Date"};
        appointmentTableModel = new DefaultTableModel(columns, 0);
        appointmentTable = new JTable(appointmentTableModel);
        panel.add(new JScrollPane(appointmentTable), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new FlowLayout());

        patientCombo = new JComboBox<>();
        doctorCombo = new JComboBox<>();
        JTextField dateField = new JTextField(8);
        JButton addBtn = new JButton("Add Appointment");

        refreshAppointmentCombos(); // fill dropdowns

        formPanel.add(new JLabel("Patient:")); formPanel.add(patientCombo);
        formPanel.add(new JLabel("Doctor:")); formPanel.add(doctorCombo);
        formPanel.add(new JLabel("Date(YYYY-MM-DD):")); formPanel.add(dateField);
        formPanel.add(addBtn);

        addBtn.addActionListener(e -> {
            Patient selectedPatient = (Patient) patientCombo.getSelectedItem();
            Doctor selectedDoctor = (Doctor) doctorCombo.getSelectedItem();
            if (selectedPatient != null && selectedDoctor != null) {
                hospital.addAppointment(selectedPatient.getId(), selectedDoctor.getId(), dateField.getText());
                refreshAppointmentTable();
                dateField.setText("");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        refreshAppointmentTable();
        return panel;
    }

    private void refreshAppointmentTable(){
        appointmentTableModel.setRowCount(0);
        for(Appointment a:hospital.getAllAppointments())
            appointmentTableModel.addRow(new Object[]{a.getId(),a.getPatient().getName(),a.getDoctor().getName(),a.getDate()});
    }

    private void refreshAppointmentCombos() {
        patientCombo.removeAllItems();
        for(Patient p:hospital.getAllPatients()) patientCombo.addItem(p);

        doctorCombo.removeAllItems();
        for(Doctor d:hospital.getAllDoctors()) doctorCombo.addItem(d);
    }

    // -------------------- BILL PANEL --------------------
    private JPanel createBillPanel(){
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {"ID","Patient","Amount"};
        billTableModel = new DefaultTableModel(columns,0);
        billTable = new JTable(billTableModel);
        panel.add(new JScrollPane(billTable),BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new FlowLayout());
        billPatientCombo = new JComboBox<>();
        JTextField amountField = new JTextField(5);
        JButton addBtn = new JButton("Generate Bill");

        refreshBillPatientCombo();

        formPanel.add(new JLabel("Patient:")); formPanel.add(billPatientCombo);
        formPanel.add(new JLabel("Amount:")); formPanel.add(amountField);
        formPanel.add(addBtn);

        addBtn.addActionListener(e->{
            Patient selectedPatient = (Patient) billPatientCombo.getSelectedItem();
            if(selectedPatient != null) {
                hospital.generateBill(selectedPatient.getId(), Double.parseDouble(amountField.getText()));
                refreshBillTable();
                amountField.setText("");
            }
        });

        panel.add(formPanel,BorderLayout.NORTH);
        refreshBillTable();
        return panel;
    }

    private void refreshBillTable(){
        billTableModel.setRowCount(0);
        for(Bill b:hospital.getAllBills())
            billTableModel.addRow(new Object[]{b.getId(),b.getPatient().getName(),b.getAmount()});
    }

    private void refreshBillPatientCombo() {
        billPatientCombo.removeAllItems();
        for(Patient p:hospital.getAllPatients()) billPatientCombo.addItem(p);
    }

    private void clearFields(JTextField... fields){ for(JTextField f:fields) f.setText(""); }

    public static void main(String[] args){
        Hospital hospital = new Hospital();
        new HospitalGUI(hospital);
    }
}
