public class Appointment {
    private int appointmentId;
    private int patientId;
    private String patientName;
    private int doctorId;
    private String doctorName;
    private String date;
    private String time;
    private String status;
    private String symptoms;

    public Appointment(int appointmentId, int patientId, String patientName,
                       int doctorId, String doctorName, String date, String time, String symptoms) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
        this.symptoms = symptoms;
        this.status = "Scheduled";
    }

    // Getters
    public int getAppointmentId() { return appointmentId; }
    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public int getDoctorId() { return doctorId; }
    public String getDoctorName() { return doctorName; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
    public String getSymptoms() { return symptoms; }

    // Setters
    public void setStatus(String status) { this.status = status; }
    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }

    @Override
    public String toString() {
        return String.format("Appt ID: %d | Patient: %s (ID: %d) | Doctor: Dr.%s (ID: %d) | Date: %s | Time: %s | Status: %s",
                appointmentId, patientName, patientId, doctorName, doctorId, date, time, status);
    }

    public String getDetails() {
        return String.format("\n--- Appointment Details ---\n" +
                        "Appointment ID: %d\n" +
                        "Patient: %s (ID: %d)\n" +
                        "Doctor: Dr.%s (ID: %d)\n" +
                        "Date: %s\n" +
                        "Time: %s\n" +
                        "Symptoms: %s\n" +
                        "Status: %s\n",
                appointmentId, patientName, patientId, doctorName, doctorId, date, time, symptoms, status);
    }
}