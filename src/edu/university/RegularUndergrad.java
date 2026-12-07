package edu.university;

public final class RegularUndergrad extends AbstractCourseEntity implements BillingAccount {
    private final String program;
    private double discountRate;
    private double balance;
    private boolean cleared;

    public RegularUndergrad(String id, String name, String program) {
        super(id, name, 24, false);
        this.program = requireText(program, "Program");
    }

    @Override public String getTypeLabel() { return "UNDERGRAD"; }
    @Override public String listDescription() { return super.listDescription() + " (" + program + ")"; }
    @Override public void registerToSystem() { System.out.println("[REG] Undergrad " + getFullName() + " (" + getId() + ") registered under " + program); }
    @Override public double calculateTuitionOrStipend() { balance = Math.max(0, getTotalUnits() * 1500.0 + 4500.0) * (1 - discountRate); return balance; }
    @Override public String getGrantPrompt() { return "Enter discount rate (0.00 to 1.00, e.g., 0.20): "; }
    @Override public String applyScholarshipOrGrant(double value) {
        if (value < 0 || value > 1) return "[ERROR] Discount rate must be between 0 and 1.";
        discountRate = value;
        return "[GRANT] Applied " + (value * 100) + "% discount to " + getFullName();
    }
    @Override public String processPayment(double amount) {
        if (amount <= 0) return "[ERROR] Payment must be greater than zero.";
        balance = Math.max(0, balance - amount);
        return "[BILLING] Payment of PHP " + amount + " received. Remaining balance: PHP " + balance;
    }
    @Override public double getBalance() { return balance; }
    @Override public void issueRecord() { System.out.println("=== OFFICIAL RECORD: " + getFullName() + " [" + getId() + "] ===\nProgram: " + program + " | Units: " + getTotalUnits() + "\nCourses: " + getCourseSummary() + "\nCurrent Balance: PHP " + balance); }
    @Override public void approveClearance() { cleared = balance <= 0; System.out.println(cleared ? "[CLEARANCE] " + getFullName() + " is CLEARED for exams." : "[CLEARANCE] HOLD: " + getFullName() + " still owes PHP " + balance); }
}
