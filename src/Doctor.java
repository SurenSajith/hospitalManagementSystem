public class Doctor {
    private int doctorId;
    private String name;
    private String specialization;
    private String phone;
    private String email;
    private double consultationFee;
    private boolean available;

    public Doctor(int doctorId, String name, String specialization, String phone, String email, double consultationFee) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
        this.email = email;
        this.consultationFee = consultationFee;
        this.available = true;
    }

    // Getters
    public int getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public double getConsultationFee() { return consultationFee; }
    public boolean isAvailable() { return available; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return String.format("ID: %d | Dr. %s | Specialization: %s | Phone: %s | Email: %s | Fee: $%.2f | Available: %s",
                doctorId, name, specialization, phone, email, consultationFee, available ? "Yes" : "No");
    }
}