package lhm;

public class Main {

    public static void main(String[] args) {

        HospitalManagementSystem hospital =
                new HospitalManagementSystem();

        Receptionist receptionist =
                new Receptionist("R001", "Sarah", "0501111111");

        Patient patient =
                new Patient("P001", "John", "0502222222");

        MedicalRecord record =
                new MedicalRecord("Previous heart condition", "Penicillin");

        patient.setMedicalRecord(record);

        receptionist.registerPatient(patient);
        hospital.registerPatient(patient);

        System.out.println("\nPatient Medical Information:");
        System.out.println("Medical History: "
                + patient.getMedicalRecord().getMedicalHistory());
        System.out.println("Allergies: "
                + patient.getMedicalRecord().getAllergies());

        Practitioner practitioner =
                new Practitioner("PR001", "Dr. Smith",
                        "0503333333", "Cardiology");

        hospital.addPractitioner(practitioner);

        patient.requestAppointment();

        Appointment appointment = hospital.bookAppointment(
                "A001", "20-12-2026", patient);

        if (appointment != null) {

            receptionist.bookAppointment(appointment);

            double cost = 500.0;
            int duration = 5;

            System.out.println("\nEstimated Treatment Cost: AED " + cost);
            System.out.println("Estimated Duration: "
                    + duration + " days");

            boolean patientApproval = true;

            TreatmentCourse course = hospital.createTreatmentCourse(
                    "TC001",
                    "Cardiology Consultation",
                    cost,
                    duration,
                    patient,
                    appointment,
                    patientApproval);

            if (course != null) {
                System.out.println("Treatment Course ID: "
                        + course.getCourseId());
                System.out.println("Appointment Status: "
                        + appointment.getStatus());
                System.out.println("\nAppointment confirmation sent.");
            }
System.out.println("\nTesting duplicate treatment course ID:");

hospital.createTreatmentCourse(
        "TC001",
        "Second Cardiology Consultation",
        600.0,
        3,
        patient,
        appointment,
        true
);
        }
    }
}
