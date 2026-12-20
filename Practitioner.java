package lhm;

public class Practitioner extends Person {

    private String speciality;
    private boolean available;

    public Practitioner(String id, String name, String contactNumber,
                        String speciality) {
        super(id, name, contactNumber);
        this.speciality = speciality;
        this.available = true;
    }

    public String getSpeciality() {
        return speciality;
    }

    public boolean checkAvailability() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
