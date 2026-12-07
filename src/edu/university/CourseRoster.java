package edu.university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CourseRoster {
    private final List<Course> courses = new ArrayList<Course>();
    private final int maximumUnits;
    private final boolean auditOnly;
    private int totalUnits;

    public CourseRoster(int maximumUnits, boolean auditOnly) {
        this.maximumUnits = maximumUnits;
        this.auditOnly = auditOnly;
    }

    public boolean enroll(String code, int units) {
        if (code == null || code.trim().isEmpty()) return false;
        if (!auditOnly && (units <= 0 || units > maximumUnits - totalUnits)) return false;
        if (findIndex(code) >= 0) return false;
        Course course = new Course(code, auditOnly ? 0 : units, auditOnly);
        courses.add(course);
        totalUnits += course.getUnits();
        return true;
    }

    public boolean drop(String code) {
        int index = findIndex(code);
        if (index < 0) return false;
        totalUnits -= courses.remove(index).getUnits();
        return true;
    }

    private int findIndex(String code) {
        if (code == null) return -1;
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCode().equalsIgnoreCase(code.trim())) return i;
        }
        return -1;
    }

    public int getTotalUnits() { return totalUnits; }
    public int size() { return courses.size(); }
    public List<Course> getCourses() { return Collections.unmodifiableList(courses); }
    @Override public String toString() { return courses.toString(); }
}
