package edu.university;

import java.util.List;

public abstract class AbstractCourseEntity extends UniversityEntity implements CourseEnrollee {
    private final CourseRoster roster;

    protected AbstractCourseEntity(String id, String fullName, int maximumUnits, boolean auditOnly) {
        super(id, fullName);
        roster = new CourseRoster(maximumUnits, auditOnly);
    }

    protected CourseRoster getRoster() { return roster; }
    @Override public int getTotalUnits() { return roster.getTotalUnits(); }
    @Override public String getCourseSummary() { return roster.toString(); }
    protected List<Course> getCourses() { return roster.getCourses(); }

    @Override public String enrollCourse(String courseCode, int units) {
        if (roster.enroll(courseCode, units)) return "[ENROLL] Added " + courseCode + " to " + getFullName();
        return "[ERROR] Course was not added. Check its code, units, duplicate status, and unit limit.";
    }

    @Override public String dropCourse(String courseCode) {
        return roster.drop(courseCode) ? "[DROP] Dropped " + courseCode + " for " + getFullName()
                : "[WARN] Course not found.";
    }
}
