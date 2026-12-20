package lhm;

import java.util.ArrayList;

public class HospitalManagementSystem {

    private ArrayList<Patient> patients;
    private ArrayList<Practitioner> practitioners;
    private ArrayList<Appointment> appointments;
    private ArrayList<TreatmentCourse> treatmentCourses;

    public HospitalManagementSystem() {
        patients = new ArrayList<>();
        practitioners = new ArrayList<>();
        appointments = new ArrayList<>();
        treatmentCourses = new ArrayList<>();
    }

    public void registerPatient(Patient patient) {

    for (Patient existingPatient : patients) {

        if (existingPatient.getId().equals(patient.getId())) {
            System.out.println("Patient is already registered.");
            return;
        }
    }

    patients.add(patient);
    System.out.println("Patient registered: " + patient.getName());
}

    public void addPractitioner(Practitioner practitioner) {
        practitioners.add(practitioner);
    }

    public Appointment bookAppointment(String appointmentId,
                                   String appointmentDate,
                                   Patient patient) {
        
for (Appointment existingAppointment : appointments) {

    if (existingAppointment.getAppointmentId().equals(appointmentId)) {
        System.out.println("Appointment ID already exists.");
        return null;
    }
}

    
    boolean registered = false;

    for (Patient existingPatient : patients) {
        if (existingPatient.getId().equals(patient.getId())) {
            registered = true;
            break;
        }
    }

    if (!registered) {
        System.out.println("Patient is not registered.");
        return null;
    }

    
    for (Practitioner practitioner : practitioners) {

        if (practitioner.checkAvailability()) {

            Appointment appointment = new Appointment(
                    appointmentId, appointmentDate,
                    patient, practitioner);

            appointments.add(appointment);
            practitioner.setAvailable(false);

            System.out.println("Appointment booked successfully.");
            System.out.println("Assigned practitioner: "
                    + practitioner.getName());

            return appointment;
        }
    }

    System.out.println("No practitioner is currently available.");
    return null;
}
    
public TreatmentCourse createTreatmentCourse(
        String courseId,
        String description,
        double estimatedCost,
        int estimatedDuration,
        Patient patient,
        Appointment appointment,
        boolean patientApproval) {

    for (TreatmentCourse existingCourse : treatmentCourses) {
        if (existingCourse.getCourseId().equals(courseId)) {
            System.out.println("Treatment Course ID already exists.");
            return null;
        }
    }

    if (!patientApproval) {
        System.out.println("Patient did not approve the estimated cost.");
        return null;
    }

    if (appointment == null || !appointments.contains(appointment)) {
        System.out.println("Invalid appointment. Treatment cannot be created.");
        return null;
    }
    if (!appointment.getPatient().getId().equals(patient.getId())) {
        System.out.println("Patient does not match the appointment.");
        return null;
}
    if (estimatedCost <= 0 || estimatedDuration <= 0) {
        System.out.println("Invalid treatment cost or duration.");
        return null;
    }

    TreatmentCourse course = new TreatmentCourse(
            courseId,
            description,
            estimatedCost,
            estimatedDuration,
            patient,
            appointment
    );

    treatmentCourses.add(course);

    appointment.setStatus("Treatment Started");

    System.out.println("Treatment course created successfully.");

    return course;
}
}
