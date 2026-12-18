public class Patient {
    private int patientId;
    private String name;
    private int age;
    private String gender;
    private String disease;

    public Patient(int patientId, String name, int age,
                   String gender, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getDisease() {
        return disease;
    }
}
