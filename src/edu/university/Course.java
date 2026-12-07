package edu.university;

public final class Course {
    private final String code;
    private final int units;
    private final boolean auditOnly;

    public Course(String code, int units, boolean auditOnly) {
        if (code == null || code.trim().isEmpty()) throw new IllegalArgumentException("Course code cannot be blank.");
        if (units < 0) throw new IllegalArgumentException("Units cannot be negative.");
        this.code = code.trim();
        this.units = units;
        this.auditOnly = auditOnly;
    }

    public String getCode() { return code; }
    public int getUnits() { return units; }
    public boolean isAuditOnly() { return auditOnly; }

    @Override public String toString() {
        return auditOnly ? code + " [AUDIT]" : code + " (" + units + "u)";
    }
}
