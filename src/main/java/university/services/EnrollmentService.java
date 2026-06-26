package university.services;

import university.entities.Enrollment;
import university.enums.Grade;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private List<Enrollment> enrollments = new ArrayList<>();

    public void enroll(String studentId, String courseId, String semester) {
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId) && e.getSemester().equals(semester)) {
                throw new IllegalArgumentException("Student is already enrolled in this course for the given semester.");
            }
        }
        Enrollment newEnrollment = new Enrollment(studentId, courseId, semester);
        enrollments.add(newEnrollment);
    }

    public void setGrade(String studentId, String courseId, Grade grade) {
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId)) {
                e.setGrade(grade);
                return;
            }
        }
        throw new IllegalArgumentException("Enrollment not found.");
    }

    public void payCourse(String studentId, String courseId) {
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId) && e.getCourseId().equals(courseId)) {
                e.setPaid(true);
                return;
            }
        }
        throw new IllegalArgumentException("Enrollment not found.");
    }

    public List<Enrollment> getEnrollmentsByStudent(String studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId)) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Enrollment> getUnpaidEnrollments() {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (!e.isPaid()) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Enrollment> getEnrollmentsByCourse(String courseId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getCourseId().equals(courseId)) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Enrollment> getAllEnrollments() {
        return new ArrayList<>(enrollments);
    }
}
