package lhm;

public class MedicalRecord {

    private String medicalHistory;
    private String allergies;

    public MedicalRecord(String medicalHistory, String allergies) {
        this.medicalHistory = medicalHistory;
        this.allergies = allergies;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public String getAllergies() {
        return allergies;
    }
}
