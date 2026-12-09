package edu.university;

public final class ExternalAuditor extends AbstractCourseEntity implements BillingAccount {
    private final String organization;
    private final BillingLedger ledger = new BillingLedger();
    private double discountRate;

    public ExternalAuditor(String id, String name, String organization) { super(id, name, 0, true); this.organization = requireText(organization, "Organization"); }
    @Override public String getTypeLabel() { return "AUDITOR"; }
    @Override public String listDescription() { return super.listDescription() + " (" + organization + ")"; }
    @Override public void registerToSystem() { System.out.println("[REG] External Auditor " + getFullName() + " from " + organization); }
    @Override public String enrollCourse(String code, int ignoredUnits) { if (!getRoster().enroll(code, 0)) return "[ERROR] Course is blank or already on the audit list."; return "[AUDIT] Added " + code + " to audit list."; }
    @Override public String dropCourse(String code) { return getRoster().drop(code) ? "[AUDIT] Removed " + code : "[WARN] Audited course not found."; }
    @Override public double calculateTuitionOrStipend() { return ledger.assess(getRoster().size() * 2000.0 * (1 - discountRate)); }
    @Override public String getGrantPrompt() { return "Enter corporate partner discount rate (0.00 to 1.00): "; }
    @Override public String applyScholarshipOrGrant(double value) { if (!Double.isFinite(value) || value < 0 || value > 1) return "[ERROR] Discount rate must be a finite value between 0 and 1."; discountRate = value; return "[BILLING] Corporate partner discount applied."; }
    @Override public String processPayment(double amount) { if (!ledger.processPayment(amount)) return "[ERROR] Payment must be a finite amount greater than zero."; return "[BILLING] Audit fee paid: PHP " + amount + ". Remaining: PHP " + ledger.getBalance(); }
    @Override public double getBalance() { return ledger.getBalance(); }
    @Override public void issueRecord() { System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + getFullName() + " ===\nAudited Courses: " + getCourseSummary()); }
    @Override public void approveClearance() { System.out.println("[CLEARANCE] Library/Campus pass " + (ledger.getBalance() <= 0 ? "ACTIVE" : "SUSPENDED")); }
}
