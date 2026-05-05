import java.util.*;
import java.text.SimpleDateFormat;

public class HospitalManagementSystem {
    private Map<Integer, Patient> patients;
    private Map<Integer, Doctor> doctors;
    private Map<Integer, Appointment> appointments;
    private Map<Integer, Bill> bills;
    private int patientCounter;
    private int doctorCounter;
    private int appointmentCounter;
    private int billCounter;
    private Scanner scanner;

    public HospitalManagementSystem() {
        patients = new HashMap<>();
        doctors = new HashMap<>();
        appointments = new HashMap<>();
        bills = new HashMap<>();
        patientCounter = 1000;
        doctorCounter = 2000;
        appointmentCounter = 3000;
        billCounter = 4000;
        scanner = new Scanner(System.in);

        initializeSampleData();
    }

    private void initializeSampleData() {
        // Add sample doctors
        doctors.put(doctorCounter, new Doctor(doctorCounter++, "John Smith", "Cardiologist", "555-0101", "john.smith@hospital.com", 150.00));
        doctors.put(doctorCounter, new Doctor(doctorCounter++, "Sarah Johnson", "Pediatrician", "555-0102", "sarah.johnson@hospital.com", 120.00));
        doctors.put(doctorCounter, new Doctor(doctorCounter++, "Michael Brown", "Neurologist", "555-0103", "michael.brown@hospital.com", 200.00));
        doctors.put(doctorCounter, new Doctor(doctorCounter++, "Emily Davis", "Dermatologist", "555-0104", "emily.davis@hospital.com", 130.00));
        doctors.put(doctorCounter, new Doctor(doctorCounter++, "Robert Wilson", "Orthopedist", "555-0105", "robert.wilson@hospital.com", 160.00));

        // Add sample patients
        patients.put(patientCounter, new Patient(patientCounter++, "Alice Johnson", 35, "Female", "555-1001", "123 Main St, NY"));
        patients.put(patientCounter, new Patient(patientCounter++, "Bob Williams", 42, "Male", "555-1002", "456 Oak Ave, CA"));
    }

    public void displayMainMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("           HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("=".repeat(60));
            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Billing Management");
            System.out.println("5. Search & View Records");
            System.out.println("6. Reports");
            System.out.println("7. Exit");
            System.out.print("\nEnter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    patientManagement();
                    break;
                case 2:
                    doctorManagement();
                    break;
                case 3:
                    appointmentManagement();
                    break;
                case 4:
                    billingManagement();
                    break;
                case 5:
                    searchAndView();
                    break;
                case 6:
                    generateReports();
                    break;
                case 7:
                    System.out.println("\nThank you for using Hospital Management System!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void patientManagement() {
        while (true) {
            System.out.println("\n--- PATIENT MANAGEMENT ---");
            System.out.println("1. Register New Patient");
            System.out.println("2. Update Patient Details");
            System.out.println("3. Delete Patient");
            System.out.println("4. View All Patients");
            System.out.println("5. Find Patient by ID");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    updatePatient();
                    break;
                case 3:
                    deletePatient();
                    break;
                case 4:
                    viewAllPatients();
                    break;
                case 5:
                    findPatientById();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void registerPatient() {
        System.out.println("\n--- Register New Patient ---");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Gender (Male/Female/Other): ");
        String gender = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        int patientId = patientCounter++;
        Patient patient = new Patient(patientId, name, age, gender, phone, address);
        patients.put(patientId, patient);

        System.out.println("\n✅ Patient registered successfully!");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Registration Date: " + patient.getRegistrationDate());
    }

    private void updatePatient() {
        System.out.print("\nEnter Patient ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (patients.containsKey(id)) {
            Patient p = patients.get(id);
            System.out.println("\nCurrent Details: " + p);
            System.out.println("\nEnter new details (press Enter to keep current):");

            System.out.print("Name [" + p.getName() + "]: ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) p.setName(name);

            System.out.print("Age [" + p.getAge() + "]: ");
            String ageStr = scanner.nextLine();
            if (!ageStr.isEmpty()) p.setAge(Integer.parseInt(ageStr));

            System.out.print("Gender [" + p.getGender() + "]: ");
            String gender = scanner.nextLine();
            if (!gender.isEmpty()) p.setGender(gender);

            System.out.print("Phone [" + p.getPhone() + "]: ");
            String phone = scanner.nextLine();
            if (!phone.isEmpty()) p.setPhone(phone);

            System.out.print("Address [" + p.getAddress() + "]: ");
            String address = scanner.nextLine();
            if (!address.isEmpty()) p.setAddress(address);

            System.out.println("✅ Patient updated successfully!");
        } else {
            System.out.println("❌ Patient not found!");
        }
    }

    private void deletePatient() {
        System.out.print("\nEnter Patient ID to delete: ");
        int id = scanner.nextInt();

        if (patients.containsKey(id)) {
            System.out.print("Are you sure? (Y/N): ");
            char confirm = scanner.next().charAt(0);
            if (confirm == 'Y' || confirm == 'y') {
                patients.remove(id);
                System.out.println("✅ Patient deleted successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("❌ Patient not found!");
        }
    }

    private void viewAllPatients() {
        System.out.println("\n--- ALL PATIENTS ---");
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
        } else {
            for (Patient p : patients.values()) {
                System.out.println(p);
            }
            System.out.println("\nTotal Patients: " + patients.size());
        }
    }

    private void findPatientById() {
        System.out.print("\nEnter Patient ID: ");
        int id = scanner.nextInt();

        if (patients.containsKey(id)) {
            System.out.println("\n" + patients.get(id));
        } else {
            System.out.println("❌ Patient not found!");
        }
    }

    private void doctorManagement() {
        while (true) {
            System.out.println("\n--- DOCTOR MANAGEMENT ---");
            System.out.println("1. Add New Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Update Doctor Details");
            System.out.println("4. Delete Doctor");
            System.out.println("5. Find Doctor by ID");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addDoctor();
                    break;
                case 2:
                    viewAllDoctors();
                    break;
                case 3:
                    updateDoctor();
                    break;
                case 4:
                    deleteDoctor();
                    break;
                case 5:
                    findDoctorById();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void addDoctor() {
        System.out.println("\n--- Add New Doctor ---");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Specialization: ");
        String specialization = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Consultation Fee: $");
        double fee = scanner.nextDouble();

        int doctorId = doctorCounter++;
        Doctor doctor = new Doctor(doctorId, name, specialization, phone, email, fee);
        doctors.put(doctorId, doctor);

        System.out.println("\n✅ Doctor added successfully!");
        System.out.println("Doctor ID: " + doctorId);
    }

    private void viewAllDoctors() {
        System.out.println("\n--- ALL DOCTORS ---");
        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
        } else {
            for (Doctor d : doctors.values()) {
                System.out.println(d);
            }
            System.out.println("\nTotal Doctors: " + doctors.size());
        }
    }

    private void updateDoctor() {
        System.out.print("\nEnter Doctor ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (doctors.containsKey(id)) {
            Doctor d = doctors.get(id);
            System.out.println("\nCurrent Details: " + d);
            System.out.println("\nEnter new details (press Enter to keep current):");

            System.out.print("Name [" + d.getName() + "]: ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) d.setName(name);

            System.out.print("Specialization [" + d.getSpecialization() + "]: ");
            String specialization = scanner.nextLine();
            if (!specialization.isEmpty()) d.setSpecialization(specialization);

            System.out.print("Phone [" + d.getPhone() + "]: ");
            String phone = scanner.nextLine();
            if (!phone.isEmpty()) d.setPhone(phone);

            System.out.print("Email [" + d.getEmail() + "]: ");
            String email = scanner.nextLine();
            if (!email.isEmpty()) d.setEmail(email);

            System.out.print("Consultation Fee [$" + d.getConsultationFee() + "]: $");
            String feeStr = scanner.nextLine();
            if (!feeStr.isEmpty()) d.setConsultationFee(Double.parseDouble(feeStr));

            System.out.print("Available (true/false) [" + d.isAvailable() + "]: ");
            String availStr = scanner.nextLine();
            if (!availStr.isEmpty()) d.setAvailable(Boolean.parseBoolean(availStr));

            System.out.println("✅ Doctor updated successfully!");
        } else {
            System.out.println("❌ Doctor not found!");
        }
    }

    private void deleteDoctor() {
        System.out.print("\nEnter Doctor ID to delete: ");
        int id = scanner.nextInt();

        if (doctors.containsKey(id)) {
            System.out.print("Are you sure? (Y/N): ");
            char confirm = scanner.next().charAt(0);
            if (confirm == 'Y' || confirm == 'y') {
                doctors.remove(id);
                System.out.println("✅ Doctor deleted successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("❌ Doctor not found!");
        }
    }

    private void findDoctorById() {
        System.out.print("\nEnter Doctor ID: ");
        int id = scanner.nextInt();

        if (doctors.containsKey(id)) {
            System.out.println("\n" + doctors.get(id));
        } else {
            System.out.println("❌ Doctor not found!");
        }
    }

    private void appointmentManagement() {
        while (true) {
            System.out.println("\n--- APPOINTMENT MANAGEMENT ---");
            System.out.println("1. Schedule Appointment");
            System.out.println("2. Cancel Appointment");
            System.out.println("3. Reschedule Appointment");
            System.out.println("4. View All Appointments");
            System.out.println("5. View Patient Appointments");
            System.out.println("6. View Doctor Appointments");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    scheduleAppointment();
                    break;
                case 2:
                    cancelAppointment();
                    break;
                case 3:
                    rescheduleAppointment();
                    break;
                case 4:
                    viewAllAppointments();
                    break;
                case 5:
                    viewPatientAppointments();
                    break;
                case 6:
                    viewDoctorAppointments();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void scheduleAppointment() {
        System.out.println("\n--- Schedule Appointment ---");

        // Display patients
        if (patients.isEmpty()) {
            System.out.println("No patients registered. Please register a patient first.");
            return;
        }

        System.out.println("\nAvailable Patients:");
        for (Patient p : patients.values()) {
            System.out.println("ID: " + p.getPatientId() + " - " + p.getName());
        }
        System.out.print("Enter Patient ID: ");
        int patientId = scanner.nextInt();
        scanner.nextLine();

        if (!patients.containsKey(patientId)) {
            System.out.println("❌ Patient not found!");
            return;
        }
        Patient patient = patients.get(patientId);

        // Display doctors
        System.out.println("\nAvailable Doctors:");
        for (Doctor d : doctors.values()) {
            if (d.isAvailable()) {
                System.out.println("ID: " + d.getDoctorId() + " - Dr." + d.getName() + " (" + d.getSpecialization() + ")");
            }
        }
        System.out.print("Enter Doctor ID: ");
        int doctorId = scanner.nextInt();
        scanner.nextLine();

        if (!doctors.containsKey(doctorId)) {
            System.out.println("❌ Doctor not found!");
            return;
        }
        Doctor doctor = doctors.get(doctorId);

        if (!doctor.isAvailable()) {
            System.out.println("❌ Doctor is not available!");
            return;
        }

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        System.out.print("Enter Time (HH:MM): ");
        String time = scanner.nextLine();
        System.out.print("Enter Symptoms: ");
        String symptoms = scanner.nextLine();

        int appointmentId = appointmentCounter++;
        Appointment appointment = new Appointment(appointmentId, patientId, patient.getName(),
                doctorId, doctor.getName(), date, time, symptoms);
        appointments.put(appointmentId, appointment);

        System.out.println("\n✅ Appointment scheduled successfully!");
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println(appointment.getDetails());

        // Generate bill for consultation
        generateConsultationBill(patientId, patient.getName(), doctor.getConsultationFee());
    }

    private void generateConsultationBill(int patientId, String patientName, double amount) {
        int billId = billCounter++;
        Bill bill = new Bill(billId, patientId, patientName, amount, "Consultation Fee");
        bills.put(billId, bill);
        System.out.println("\n💰 Bill generated: $" + amount);
        System.out.println("Bill ID: " + billId);
    }

    private void cancelAppointment() {
        System.out.print("\nEnter Appointment ID to cancel: ");
        int id = scanner.nextInt();

        if (appointments.containsKey(id)) {
            Appointment app = appointments.get(id);
            System.out.println(app.getDetails());
            System.out.print("Confirm cancellation? (Y/N): ");
            char confirm = scanner.next().charAt(0);
            if (confirm == 'Y' || confirm == 'y') {
                app.setStatus("Cancelled");
                System.out.println("✅ Appointment cancelled successfully!");
            } else {
                System.out.println("Cancellation cancelled.");
            }
        } else {
            System.out.println("❌ Appointment not found!");
        }
    }

    private void rescheduleAppointment() {
        System.out.print("\nEnter Appointment ID to reschedule: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (appointments.containsKey(id)) {
            Appointment app = appointments.get(id);
            System.out.println("Current Details:");
            System.out.println(app.getDetails());

            System.out.print("Enter New Date (YYYY-MM-DD): ");
            String newDate = scanner.nextLine();
            System.out.print("Enter New Time (HH:MM): ");
            String newTime = scanner.nextLine();

            app.setDate(newDate);
            app.setTime(newTime);

            System.out.println("✅ Appointment rescheduled successfully!");
            System.out.println(app.getDetails());
        } else {
            System.out.println("❌ Appointment not found!");
        }
    }

    private void viewAllAppointments() {
        System.out.println("\n--- ALL APPOINTMENTS ---");
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
        } else {
            for (Appointment app : appointments.values()) {
                System.out.println(app);
            }
            System.out.println("\nTotal Appointments: " + appointments.size());
        }
    }

    private void viewPatientAppointments() {
        System.out.print("\nEnter Patient ID: ");
        int patientId = scanner.nextInt();

        boolean found = false;
        System.out.println("\n--- Appointments for Patient ID: " + patientId + " ---");
        for (Appointment app : appointments.values()) {
            if (app.getPatientId() == patientId) {
                System.out.println(app.getDetails());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No appointments found for this patient.");
        }
    }

    private void viewDoctorAppointments() {
        System.out.print("\nEnter Doctor ID: ");
        int doctorId = scanner.nextInt();

        boolean found = false;
        System.out.println("\n--- Appointments for Doctor ID: " + doctorId + " ---");
        for (Appointment app : appointments.values()) {
            if (app.getDoctorId() == doctorId) {
                System.out.println(app.getDetails());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No appointments found for this doctor.");
        }
    }

    private void billingManagement() {
        while (true) {
            System.out.println("\n--- BILLING MANAGEMENT ---");
            System.out.println("1. Generate New Bill");
            System.out.println("2. Pay Bill");
            System.out.println("3. View All Bills");
            System.out.println("4. View Patient Bills");
            System.out.println("5. View Unpaid Bills");
            System.out.println("6. Generate Invoice");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    generateBill();
                    break;
                case 2:
                    payBill();
                    break;
                case 3:
                    viewAllBills();
                    break;
                case 4:
                    viewPatientBills();
                    break;
                case 5:
                    viewUnpaidBills();
                    break;
                case 6:
                    generateInvoice();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void generateBill() {
        System.out.println("\n--- Generate Bill ---");

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        System.out.print("Enter Patient ID: ");
        int patientId = scanner.nextInt();
        scanner.nextLine();

        if (!patients.containsKey(patientId)) {
            System.out.println("❌ Patient not found!");
            return;
        }

        Patient patient = patients.get(patientId);
        System.out.print("Enter Bill Description: ");
        String description = scanner.nextLine();
        System.out.print("Enter Amount: $");
        double amount = scanner.nextDouble();

        int billId = billCounter++;
        Bill bill = new Bill(billId, patientId, patient.getName(), amount, description);
        bills.put(billId, bill);

        System.out.println("\n✅ Bill generated successfully!");
        System.out.println("Bill ID: " + billId);
        System.out.println(bill);
    }

    private void payBill() {
        System.out.print("\nEnter Bill ID to pay: ");
        int billId = scanner.nextInt();

        if (bills.containsKey(billId)) {
            Bill bill = bills.get(billId);
            if (bill.isPaid()) {
                System.out.println("❌ This bill is already paid!");
                return;
            }

            System.out.println("\nBill Details:");
            System.out.println(bill);
            System.out.print("\nConfirm payment? (Y/N): ");
            char confirm = scanner.next().charAt(0);

            if (confirm == 'Y' || confirm == 'y') {
                bill.setPaid(true);
                System.out.println("✅ Payment successful!");
                System.out.println(bill.getInvoice());
            } else {
                System.out.println("Payment cancelled.");
            }
        } else {
            System.out.println("❌ Bill not found!");
        }
    }

    private void viewAllBills() {
        System.out.println("\n--- ALL BILLS ---");
        if (bills.isEmpty()) {
            System.out.println("No bills generated.");
        } else {
            for (Bill bill : bills.values()) {
                System.out.println(bill);
            }

            double totalAmount = bills.values().stream().mapToDouble(Bill::getAmount).sum();
            double paidAmount = bills.values().stream().filter(Bill::isPaid).mapToDouble(Bill::getAmount).sum();
            double pendingAmount = totalAmount - paidAmount;

            System.out.println("\n--- SUMMARY ---");
            System.out.printf("Total Bills: %d%n", bills.size());
            System.out.printf("Total Amount: $%.2f%n", totalAmount);
            System.out.printf("Paid Amount: $%.2f%n", paidAmount);
            System.out.printf("Pending Amount: $%.2f%n", pendingAmount);
        }
    }

    private void viewPatientBills() {
        System.out.print("\nEnter Patient ID: ");
        int patientId = scanner.nextInt();

        boolean found = false;
        double total = 0;
        System.out.println("\n--- Bills for Patient ID: " + patientId + " ---");
        for (Bill bill : bills.values()) {
            if (bill.getPatientId() == patientId) {
                System.out.println(bill);
                total += bill.getAmount();
                found = true;
            }
        }
        if (found) {
            System.out.printf("\nTotal Amount: $%.2f%n", total);
        } else {
            System.out.println("No bills found for this patient.");
        }
    }

    private void viewUnpaidBills() {
        System.out.println("\n--- UNPAID BILLS ---");
        boolean found = false;
        for (Bill bill : bills.values()) {
            if (!bill.isPaid()) {
                System.out.println(bill);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No unpaid bills.");
        }
    }

    private void generateInvoice() {
        System.out.print("\nEnter Bill ID: ");
        int billId = scanner.nextInt();

        if (bills.containsKey(billId)) {
            System.out.println(bills.get(billId).getInvoice());
        } else {
            System.out.println("❌ Bill not found!");
        }
    }

    private void searchAndView() {
        while (true) {
            System.out.println("\n--- SEARCH & VIEW RECORDS ---");
            System.out.println("1. Search Patient by Name");
            System.out.println("2. Search Doctor by Specialization");
            System.out.println("3. View Today's Appointments");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    searchPatientByName();
                    break;
                case 2:
                    searchDoctorBySpecialization();
                    break;
                case 3:
                    viewTodaysAppointments();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void searchPatientByName() {
        System.out.print("\nEnter Patient Name (or partial): ");
        String name = scanner.nextLine().toLowerCase();

        boolean found = false;
        System.out.println("\n--- Search Results ---");
        for (Patient p : patients.values()) {
            if (p.getName().toLowerCase().contains(name)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No patients found with name containing: " + name);
        }
    }

    private void searchDoctorBySpecialization() {
        System.out.print("\nEnter Specialization: ");
        String specialization = scanner.nextLine().toLowerCase();

        boolean found = false;
        System.out.println("\n--- Search Results ---");
        for (Doctor d : doctors.values()) {
            if (d.getSpecialization().toLowerCase().contains(specialization)) {
                System.out.println(d);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No doctors found with specialization: " + specialization);
        }
    }

    private void viewTodaysAppointments() {
        String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        System.out.println("\n--- TODAY'S APPOINTMENTS (" + today + ") ---");

        boolean found = false;
        for (Appointment app : appointments.values()) {
            if (app.getDate().equals(today) && !app.getStatus().equals("Cancelled")) {
                System.out.println(app.getDetails());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No appointments scheduled for today.");
        }
    }

    private void generateReports() {
        while (true) {
            System.out.println("\n--- REPORTS ---");
            System.out.println("1. Patient Statistics");
            System.out.println("2. Financial Report");
            System.out.println("3. Appointment Summary");
            System.out.println("4. Doctor Performance");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    patientStatistics();
                    break;
                case 2:
                    financialReport();
                    break;
                case 3:
                    appointmentSummary();
                    break;
                case 4:
                    doctorPerformance();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void patientStatistics() {
        System.out.println("\n--- PATIENT STATISTICS ---");
        System.out.println("Total Patients: " + patients.size());

        if (!patients.isEmpty()) {
            int male = 0, female = 0, other = 0;
            int totalAge = 0;
            int minAge = Integer.MAX_VALUE, maxAge = Integer.MIN_VALUE;

            for (Patient p : patients.values()) {
                String gender = p.getGender().toLowerCase();
                if (gender.equals("male")) male++;
                else if (gender.equals("female")) female++;
                else other++;

                totalAge += p.getAge();
                minAge = Math.min(minAge, p.getAge());
                maxAge = Math.max(maxAge, p.getAge());
            }

            System.out.println("Gender Distribution:");
            System.out.println("  Male: " + male);
            System.out.println("  Female: " + female);
            System.out.println("  Other: " + other);
            System.out.printf("Average Age: %.1f%n", (double) totalAge / patients.size());
            System.out.println("Age Range: " + minAge + " - " + maxAge);
        }
    }

    private void financialReport() {
        System.out.println("\n--- FINANCIAL REPORT ---");

        double totalRevenue = 0;
        double paidRevenue = 0;
        double pendingRevenue = 0;

        for (Bill bill : bills.values()) {
            totalRevenue += bill.getAmount();
            if (bill.isPaid()) {
                paidRevenue += bill.getAmount();
            } else {
                pendingRevenue += bill.getAmount();
            }
        }

        System.out.printf("Total Revenue Generated: $%.2f%n", totalRevenue);
        System.out.printf("Revenue Collected: $%.2f%n", paidRevenue);
        System.out.printf("Pending Payments: $%.2f%n", pendingRevenue);
        System.out.printf("Collection Rate: %.1f%%%n",
                totalRevenue > 0 ? (paidRevenue / totalRevenue) * 100 : 0);
    }

    private void appointmentSummary() {
        System.out.println("\n--- APPOINTMENT SUMMARY ---");
        System.out.println("Total Appointments: " + appointments.size());

        int scheduled = 0, cancelled = 0;
        for (Appointment app : appointments.values()) {
            if (app.getStatus().equals("Cancelled")) {
                cancelled++;
            } else {
                scheduled++;
            }
        }

        System.out.println("Scheduled: " + scheduled);
        System.out.println("Cancelled: " + cancelled);
        System.out.printf("Completion Rate: %.1f%%%n",
                appointments.size() > 0 ? (double) scheduled / appointments.size() * 100 : 0);
    }

    private void doctorPerformance() {
        System.out.println("\n--- DOCTOR PERFORMANCE ---");

        for (Doctor d : doctors.values()) {
            int appointmentCount = 0;
            for (Appointment app : appointments.values()) {
                if (app.getDoctorId() == d.getDoctorId() && !app.getStatus().equals("Cancelled")) {
                    appointmentCount++;
                }
            }
            System.out.printf("Dr. %s - Appointments: %d%n", d.getName(), appointmentCount);
        }
    }
}