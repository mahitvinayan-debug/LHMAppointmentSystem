package lhm;

public class Patient extends Person {

    private MedicalRecord medicalRecord;

    public Patient(String id, String name, String contactNumber) {
        super(id, name, contactNumber);
    }

    public void setMedicalRecord(MedicalRecord record) {
        this.medicalRecord = record;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    public void requestAppointment() {
        System.out.println("Appointment requested by: " + name);
    }
}
