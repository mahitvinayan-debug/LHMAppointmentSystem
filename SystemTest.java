
package lhm;

public class SystemTest {

    static class TestData {
        HospitalManagementSystem hospital;
        Patient patient;
        Practitioner practitioner;

        TestData() {
            hospital = new HospitalManagementSystem();

            patient = new Patient(
                    "P001", "John", "0502222222");

            practitioner = new Practitioner(
                    "PR001", "Dr. Smith",
                    "0503333333", "Cardiology");

            hospital.registerPatient(patient);
            hospital.addPractitioner(practitioner);
        }

        Appointment bookAppointment() {
            return hospital.bookAppointment(
                    "A001", "20-12-2026", patient);
        }
    }

    public static void check(boolean condition, String testName) {
        if (condition) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
            throw new AssertionError(testName);
        }
    }

    public static void main(String[] args) {

        System.out.println("===== LHM SYSTEM TESTING =====\n");

        TestData test1 = new TestData();

        Appointment appointment1 = test1.bookAppointment();

        check(appointment1 != null,
                "Successful appointment booking");

        check(!test1.practitioner.checkAvailability(),
                "Practitioner availability updated");

        TestData test2 = new TestData();

        Patient newPatient = new Patient(
                "P002", "David", "0504444444");

        Appointment appointment2 =
                test2.hospital.bookAppointment(
                        "A002", "21-12-2026", newPatient);

        check(appointment2 == null,
                "Unregistered patient rejected");

        TestData test3 = new TestData();

        test3.bookAppointment();

        Appointment duplicateAppointment =
                test3.hospital.bookAppointment(
                        "A001", "21-12-2026", test3.patient);

        check(duplicateAppointment == null,
                "Duplicate appointment ID rejected");

        TestData test4 = new TestData();

        Appointment appointment4 = test4.bookAppointment();

        TreatmentCourse course4 =
                test4.hospital.createTreatmentCourse(
                        "TC001", "Consultation",
                        500.0, 5,
                        test4.patient, appointment4, false);

        check(course4 == null,
                "Treatment without patient approval rejected");

        TestData test5 = new TestData();

        Appointment appointment5 = test5.bookAppointment();

        TreatmentCourse course5 =
                test5.hospital.createTreatmentCourse(
                        "TC001", "Consultation",
                        0.0, 5,
                        test5.patient, appointment5, true);

        check(course5 == null,
                "Invalid treatment cost rejected");

        TestData test6 = new TestData();

        Appointment appointment6 = test6.bookAppointment();

        TreatmentCourse course6 =
                test6.hospital.createTreatmentCourse(
                        "TC001", "Consultation",
                        500.0, 5,
                        test6.patient, appointment6, true);

        check(course6 != null,
                "Successful treatment course creation");

        check(appointment6.getStatus().equals("Treatment Started"),
                "Appointment status updated");

        TreatmentCourse duplicateCourse =
                test6.hospital.createTreatmentCourse(
                        "TC001", "Second Consultation",
                        600.0, 3,
                        test6.patient, appointment6, true);

        check(duplicateCourse == null,
                "Duplicate treatment course ID rejected");

        TestData test8 = new TestData();

        Appointment appointment8 = test8.bookAppointment();

        Patient differentPatient = new Patient(
                "P002", "David", "0504444444");

        TreatmentCourse wrongPatientCourse =
                test8.hospital.createTreatmentCourse(
                        "TC002", "Consultation",
                        500.0, 5,
                        differentPatient, appointment8, true);

        check(wrongPatientCourse == null,
                "Incorrect patient and appointment rejected");

        System.out.println("\n===== TESTING COMPLETED =====");
    }
}

