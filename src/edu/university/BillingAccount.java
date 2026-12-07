package edu.university;

public interface BillingAccount {
    double calculateTuitionOrStipend();
    String applyScholarshipOrGrant(double value);
    String processPayment(double amount);
    double getBalance();
    String getGrantPrompt();
}
