package edu.university;

public interface CourseEnrollee {
    String enrollCourse(String courseCode, int units);
    String dropCourse(String courseCode);
    int getTotalUnits();
    String getCourseSummary();
}
