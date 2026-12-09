package edu.university;

/** Tracks an assessed amount and its remaining balance without erasing payments. */
public final class BillingLedger {
    private double balance;
    private double assessedAmount;
    private double amountPaid;

    /**
     * Replaces the current assessment and derives the due balance from the
     * cumulative payment amount. A lower assessment cannot erase payments.
     */
    public double assess(double amount) {
        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Assessment must be a finite, nonnegative amount.");
        }
        assessedAmount = amount;
        balance = Math.max(0.0, assessedAmount - amountPaid);
        return balance;
    }

    /** Returns false for zero, negative, or non-finite payment values. */
    public boolean processPayment(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) return false;
        double appliedAmount = Math.min(amount, balance);
        amountPaid += appliedAmount;
        balance = Math.max(0.0, assessedAmount - amountPaid);
        return true;
    }

    public double getBalance() {
        return balance;
    }
}
