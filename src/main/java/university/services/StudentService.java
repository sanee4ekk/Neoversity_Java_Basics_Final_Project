package university.services;

import university.entities.Student;
import university.enums.StudentStatus;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        for (Student s : students) {
            if (s.getId().equals(student.getId())) {
                throw new IllegalArgumentException("Student with ID " + student.getId() + " already exists.");
            }
        }
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public void updateStudent(String id, String newName, String newEmail, int newYear) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                s.setName(newName);
                s.setEmail(newEmail);
                s.setYearOfStudy(newYear);
                return;
            }
        }
        throw new IllegalArgumentException("Student not found.");
    }

    public void deleteStudent(String id) {
        boolean removed = students.removeIf(s -> s.getId().equals(id));
        if (!removed) {
            throw new IllegalArgumentException("Student not found.");
        }
    }

    public void changeStatus(String id, StudentStatus status) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                s.setStatus(status);
                return;
            }
        }
        throw new IllegalArgumentException("Student not found.");
    }

    public List<Student> filterByStatus(StudentStatus status) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getStatus() == status) {
                result.add(s);
            }
        }
        return result;
    }

    public List<Student> filterByYear(int year) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getYearOfStudy() == year) {
                result.add(s);
            }
        }
        return result;
    }

    public void sortByName() {
        // Сортуємо студентів за алфавітом (метод бульбашки)
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (students.get(j).getName().compareToIgnoreCase(students.get(j + 1).getName()) > 0) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
    }

    public List<Student> searchByNameOrEmail(String query) {
        List<Student> result = new ArrayList<>();
        String q = query.toLowerCase();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(q) || s.getEmail().toLowerCase().contains(q)) {
                result.add(s);
            }
        }
        return result;
    }
}
