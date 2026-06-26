package university.entities;

import university.enums.StudentStatus;

public class Student extends Person {
    private StudentStatus status;
    private int yearOfStudy;

    public Student(String id, String name, String email, StudentStatus status, int yearOfStudy) {
        super(id, name, email);
        if (yearOfStudy < 1) {
            throw new IllegalArgumentException("Year of study must be at least 1.");
        }
        this.status = status;
        this.yearOfStudy = yearOfStudy;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    public void setYearOfStudy(int yearOfStudy) {
        if (yearOfStudy < 1) {
            throw new IllegalArgumentException("Year of study must be at least 1.");
        }
        this.yearOfStudy = yearOfStudy;
    }

    @Override
    public String toString() {
        return "Student[" + super.toString() + ", Status: " + status + ", Year: " + yearOfStudy + "]";
    }
}
