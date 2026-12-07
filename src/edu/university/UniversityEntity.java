package edu.university;

public abstract class UniversityEntity {
    private final String id;
    private final String fullName;

    protected UniversityEntity(String id, String fullName) {
        this.id = requireText(id, "ID");
        this.fullName = requireText(fullName, "Full name");
    }

    public final String getId() { return id; }
    public final String getFullName() { return fullName; }

    protected static String requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " cannot be blank.");
        }
        return value.trim();
    }

    public abstract String getTypeLabel();
    public abstract void registerToSystem();
    public abstract void issueRecord();
    public abstract void approveClearance();

    public String listDescription() {
        return "[" + getTypeLabel() + "] " + id + " - " + fullName;
    }
}
