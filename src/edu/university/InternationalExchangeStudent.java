package edu.university;

import java.util.Arrays;
import java.util.List;

public final class InternationalExchangeStudent extends AbstractCourseEntity implements BillingAccount, AdminUpdatable {
    private final String homeUniversity;
    private String visaStatus;
    private double discountRate;
    private double balance;

    public InternationalExchangeStudent(String id, String name, String homeUniversity, String visaStatus) {
        super(id, name, 24, false);
        this.homeUniversity = requireText(homeUniversity, "Home university");
        this.visaStatus = requireText(visaStatus, "Visa status");
    }

    @Override public String getTypeLabel() { return "EXCHANGE"; }
    @Override public String listDescription() { return super.listDescription() + " (" + homeUniversity + ")"; }
    @Override public void registerToSystem() { System.out.println("[REG] Exchange Student " + getFullName() + " from " + homeUniversity + " (Visa: " + visaStatus + ")"); }
    @Override public String enrollCourse(String code, int units) { if (!"ACTIVE".equalsIgnoreCase(visaStatus)) return "[ERROR] Cannot enroll. Visa is not ACTIVE."; return super.enrollCourse(code, units); }
    @Override public double calculateTuitionOrStipend() { balance = (5000.0 + 7500.0) * (1 - discountRate); return balance; }
    @Override public String getGrantPrompt() { return "Enter surcharge discount rate (0.00 to 1.00): "; }
    @Override public String applyScholarshipOrGrant(double value) { if (value < 0 || value > 1) return "[ERROR] Discount rate must be between 0 and 1."; discountRate = value; return "[GRANT] Applied partner MOU discount to surcharge."; }
    @Override public String processPayment(double amount) { if (amount <= 0) return "[ERROR] Payment must be greater than zero."; balance = Math.max(0, balance - amount); return "[BILLING] Foreign wire/cash payment of PHP " + amount + ". Remaining: PHP " + balance; }
    @Override public double getBalance() { return balance; }
    @Override public void issueRecord() { System.out.println("=== EXCHANGE RECORD: " + getFullName() + " (" + homeUniversity + ") ===\nVisa: " + visaStatus + " | Courses: " + getCourseSummary() + " | Due: PHP " + balance); }
    @Override public void approveClearance() { boolean cleared = balance <= 0 && "ACTIVE".equalsIgnoreCase(visaStatus); System.out.println(cleared ? "[CLEARANCE] Exchange student cleared for departure/exams." : "[CLEARANCE] HOLD: Check balance or visa status."); }
    @Override public List<String> getAdminActions() { return Arrays.asList("Update visa status"); }
    @Override public String performAdminUpdate(String action, String value) { if ("Update visa status".equals(action)) { visaStatus = requireText(value, "Visa status"); return "Updated successfully."; } return "[ERROR] Unsupported update."; }
}
