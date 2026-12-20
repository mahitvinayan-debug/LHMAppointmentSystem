package lhm;

public class TreatmentCourse {

    private String courseId;
    private String treatmentDescription;
    private double estimatedCost;
    private int estimatedDuration;
    private Patient patient;
    private Appointment appointment;

    public TreatmentCourse(String courseId, String treatmentDescription,
                           double estimatedCost, int estimatedDuration,
                           Patient patient, Appointment appointment) {
        this.courseId = courseId;
        this.treatmentDescription = treatmentDescription;
        this.estimatedCost = estimatedCost;
        this.estimatedDuration = estimatedDuration;
        this.patient = patient;
        this.appointment = appointment;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getTreatmentDescription() {
        return treatmentDescription;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public int getEstimatedDuration() {
        return estimatedDuration;
    }

    public Patient getPatient() {
        return patient;
    }

    public Appointment getAppointment() {
        return appointment;
    }
}