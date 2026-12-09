package edu.university;

import java.util.Arrays;
import java.util.List;

public final class TeachingAssistant extends AbstractCourseEntity implements BillingAccount, AdminUpdatable {
    private final String assignedCourse;
    private double monthlyStipend = 18000.0;
    private final BillingLedger ledger = new BillingLedger();

    public TeachingAssistant(String id, String name, String assignedCourse) { super(id, name, Integer.MAX_VALUE, false); this.assignedCourse = requireText(assignedCourse, "Assigned course"); }
    @Override public String getTypeLabel() { return "TA"; }
    @Override public String listDescription() { return super.listDescription() + " (Assisting: " + assignedCourse + ")"; }
    @Override public void registerToSystem() { System.out.println("[REG] Teaching Assistant " + getFullName() + " assigned to assist " + assignedCourse); }
    @Override public double calculateTuitionOrStipend() { return ledger.assess(Math.max(0.0, getTotalUnits() * 2800.0 + 6000.0 - monthlyStipend)); }
    @Override public String getGrantPrompt() { return "Enter stipend increase rate (0.00 to 1.00): "; }
    @Override public String applyScholarshipOrGrant(double value) { if (!Double.isFinite(value) || value < 0 || value > 1) return "[ERROR] Stipend increase rate must be a finite value between 0 and 1."; monthlyStipend += monthlyStipend * value; return "[PAYROLL] Increased TA stipend to PHP " + monthlyStipend; }
    @Override public String processPayment(double amount) { if (!ledger.processPayment(amount)) return "[ERROR] Payment must be a finite amount greater than zero."; return "[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + ledger.getBalance(); }
    @Override public double getBalance() { return ledger.getBalance(); }
    @Override public void issueRecord() { System.out.println("=== TA RECORD: " + getFullName() + " (Assisting: " + assignedCourse + ") ===\nEnrolled: " + getCourseSummary() + " | Net Ledger: PHP " + ledger.getBalance()); }
    @Override public void approveClearance() { System.out.println(ledger.getBalance() <= 0 ? "[CLEARANCE] TA " + getFullName() + " cleared." : "[CLEARANCE] HOLD: TA owes PHP " + ledger.getBalance()); }
    @Override public List<String> getAdminActions() { return Arrays.asList("Update monthly stipend"); }
    @Override public String performAdminUpdate(String action, String value) { if (!"Update monthly stipend".equals(action)) return "[ERROR] Unsupported update."; try { double next = Double.parseDouble(value); if (!Double.isFinite(next) || next < 0) return "[ERROR] Stipend must be a finite, nonnegative amount."; monthlyStipend = next; return "Updated successfully."; } catch (NumberFormatException e) { return "[ERROR] Enter a valid amount."; } }
}
