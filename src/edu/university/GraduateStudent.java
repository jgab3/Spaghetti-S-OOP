package edu.university;

import java.util.Arrays;
import java.util.List;

public final class GraduateStudent extends AbstractCourseEntity implements BillingAccount, AdminUpdatable {
    private String thesisTopic;
    private double researchGrant;
    private double balance;

    public GraduateStudent(String id, String name, String thesisTopic) {
        super(id, name, 12, false);
        this.thesisTopic = requireText(thesisTopic, "Thesis topic");
    }

    @Override public String getTypeLabel() { return "GRAD"; }
    @Override public String listDescription() { return super.listDescription() + " (Thesis: " + thesisTopic + ")"; }
    @Override public void registerToSystem() { System.out.println("[REG] Grad Student " + getFullName() + " (" + getId() + ") | Thesis: " + thesisTopic); }
    @Override public double calculateTuitionOrStipend() { balance = Math.max(0, getTotalUnits() * 2800.0 + 6000.0 - researchGrant); return balance; }
    @Override public String getGrantPrompt() { return "Enter flat research grant in PHP: "; }
    @Override public String applyScholarshipOrGrant(double value) { if (value < 0) return "[ERROR] Grant cannot be negative."; researchGrant = value; return "[GRANT] Applied research grant of PHP " + value + " to " + getFullName(); }
    @Override public String processPayment(double amount) { if (amount <= 0) return "[ERROR] Payment must be greater than zero."; balance = Math.max(0, balance - amount); return "[BILLING] Grad payment of PHP " + amount + " received. Remaining: PHP " + balance; }
    @Override public double getBalance() { return balance; }
    @Override public void issueRecord() { System.out.println("=== GRADUATE RECORD: " + getFullName() + " [" + getId() + "] ===\nThesis: " + thesisTopic + " | Units: " + getTotalUnits() + "\nCourses: " + getCourseSummary() + "\nCurrent Balance: PHP " + balance); }
    @Override public void approveClearance() { System.out.println(balance <= 0 ? "[CLEARANCE] Grad student " + getFullName() + " is CLEARED." : "[CLEARANCE] HOLD: Balance remaining PHP " + balance); }
    @Override public List<String> getAdminActions() { return Arrays.asList("Update thesis topic"); }
    @Override public String performAdminUpdate(String action, String value) { if ("Update thesis topic".equals(action)) { thesisTopic = requireText(value, "Thesis topic"); return "Updated successfully."; } return "[ERROR] Unsupported update."; }
}
