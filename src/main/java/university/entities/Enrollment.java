package university.entities;

import university.enums.Grade;
import university.interfaces.Payable;

public class Enrollment implements Payable {
    private String studentId;
    private String courseId;
    private String semester;
    private Grade grade;
    private boolean paid;

    public Enrollment(String studentId, String courseId, String semester) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        if (courseId == null || courseId.trim().isEmpty()) {
            throw new IllegalArgumentException("Course ID cannot be empty.");
        }
        if (semester == null || semester.trim().isEmpty()) {
            throw new IllegalArgumentException("Semester cannot be empty.");
        }
        this.studentId = studentId;
        this.courseId = courseId;
        this.semester = semester;
        this.grade = Grade.NA; // Ставимо початкову оцінку, бо поки що її немає
        this.paid = false;     // Курс за замовчуванням ще не оплачено
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getSemester() {
        return semester;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    @Override
    public boolean isPaid() {
        return paid;
    }

    @Override
    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    @Override
    public String toString() {
        return "Enrollment[StudentID: " + studentId + ", CourseID: " + courseId + 
               ", Semester: " + semester + ", Grade: " + grade + ", Paid: " + paid + "]";
    }
}
