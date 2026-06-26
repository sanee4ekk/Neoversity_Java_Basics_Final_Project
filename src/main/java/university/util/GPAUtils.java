package university.util;

import university.entities.Enrollment;
import university.entities.Student;
import university.enums.Grade;
import university.services.EnrollmentService;
import university.services.StudentService;

import java.util.List;

public class GPAUtils {

    public static double calculateGPA(List<Enrollment> enrollments) {
        if (enrollments == null || enrollments.isEmpty()) {
            return 0.0;
        }
        double totalPoints = 0;
        int count = 0;
        for (Enrollment e : enrollments) {
            if (e.getGrade() != Grade.NA) {
                totalPoints += e.getGrade().getNumericValue();
                count++;
            }
        }
        return count == 0 ? 0.0 : totalPoints / count;
    }

    public static void printTopStudents(StudentService studentService, EnrollmentService enrollmentService, int topN) {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student[] studentArray = students.toArray(new Student[0]);
        double[] gpaArray = new double[studentArray.length];

        for (int i = 0; i < studentArray.length; i++) {
            List<Enrollment> studentEnrollments = enrollmentService.getEnrollmentsByStudent(studentArray[i].getId());
            gpaArray[i] = calculateGPA(studentEnrollments);
        }

        // Сортування бульбашкою: від найвищого GPA до найнижчого
        int n = studentArray.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (gpaArray[j] < gpaArray[j + 1]) {
                    // Міняємо місцями їхні бали
                    double tempGpa = gpaArray[j];
                    gpaArray[j] = gpaArray[j + 1];
                    gpaArray[j + 1] = tempGpa;
                    // І міняємо місцями самих студентів
                    Student tempStudent = studentArray[j];
                    studentArray[j] = studentArray[j + 1];
                    studentArray[j + 1] = tempStudent;
                }
            }
        }

        System.out.println("--- Top " + topN + " Students by GPA ---");
        int count = Math.min(topN, studentArray.length);
        for (int i = 0; i < count; i++) {
            System.out.printf("%d. %s (ID: %s) - GPA: %.2f\n", (i + 1), studentArray[i].getName(), studentArray[i].getId(), gpaArray[i]);
        }
    }
}
