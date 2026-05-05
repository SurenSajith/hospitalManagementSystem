import java.text.SimpleDateFormat;
import java.util.Date;

public class Patient {
    private int patientId;
    private String name;
    private int age;
    private String gender;
    private String phone;
    private String address;
    private String registrationDate;

    public Patient(int patientId, String name, int age, String gender, String phone, String address) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.registrationDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    // Getters
    public int getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getRegistrationDate() { return registrationDate; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGender(String gender) { this.gender = gender; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Age: %d | Gender: %s | Phone: %s | Address: %s | Reg Date: %s",
                patientId, name, age, gender, phone, address, registrationDate);
    }
}