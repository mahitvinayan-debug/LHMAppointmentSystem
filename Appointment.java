package lhm;

public class Appointment {

    private String appointmentId;
    private String appointmentDate;
    private Patient patient;
    private Practitioner practitioner;
    private String status;

    public Appointment(String appointmentId, String appointmentDate,
                       Patient patient, Practitioner practitioner) {
        this.appointmentId = appointmentId;
        this.appointmentDate = appointmentDate;
        this.patient = patient;
        this.practitioner = practitioner;
        this.status = "Booked";
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public Patient getPatient() {
        return patient;
    }

    public Practitioner getPractitioner() {
        return practitioner;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}