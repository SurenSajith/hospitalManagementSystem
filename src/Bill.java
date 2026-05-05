import java.text.SimpleDateFormat;
import java.util.Date;

public class Bill {
    private int billId;
    private int patientId;
    private String patientName;
    private double amount;
    private String description;
    private boolean paid;
    private String issueDate;
    private String paymentDate;

    public Bill(int billId, int patientId, String patientName, double amount, String description) {
        this.billId = billId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.amount = amount;
        this.description = description;
        this.paid = false;
        this.issueDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        this.paymentDate = "Not Paid";
    }

    // Getters
    public int getBillId() { return billId; }
    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public boolean isPaid() { return paid; }
    public String getIssueDate() { return issueDate; }
    public String getPaymentDate() { return paymentDate; }

    // Setters
    public void setPaid(boolean paid) {
        this.paid = paid;
        if (paid) {
            this.paymentDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        }
    }

    @Override
    public String toString() {
        return String.format("Bill ID: %d | Patient: %s (ID: %d) | Amount: $%.2f | Description: %s | Paid: %s | Issue Date: %s",
                billId, patientName, patientId, amount, description, paid ? "Yes" : "No", issueDate);
    }

    public String getInvoice() {
        return String.format("\n=== INVOICE ===\n" +
                        "Bill ID: %d\n" +
                        "Patient: %s (ID: %d)\n" +
                        "Issue Date: %s\n" +
                        "Description: %s\n" +
                        "Amount: $%.2f\n" +
                        "Status: %s\n" +
                        "Payment Date: %s\n" +
                        "================",
                billId, patientName, patientId, issueDate, description, amount,
                paid ? "PAID" : "PENDING", paymentDate);
    }
}