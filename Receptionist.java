package lhm;

public class Receptionist extends Person {

    public Receptionist(String id, String name, String contactNumber) {
        super(id, name, contactNumber);
    }

    public void registerPatient(Patient patient) {
        System.out.println("Patient registered successfully: "
                + patient.getName());
    }

    public void bookAppointment(Appointment appointment) {
        System.out.println("Appointment booking requested: "
                + appointment.getAppointmentId());
    }
}
