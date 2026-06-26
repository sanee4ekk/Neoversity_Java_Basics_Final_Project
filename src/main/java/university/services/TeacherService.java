package university.services;

import university.entities.Teacher;
import university.enums.TeacherPosition;

import java.util.ArrayList;
import java.util.List;

public class TeacherService {
    private List<Teacher> teachers = new ArrayList<>();

    public void addTeacher(Teacher teacher) {
        for (Teacher t : teachers) {
            if (t.getId().equals(teacher.getId())) {
                throw new IllegalArgumentException("Teacher with ID " + teacher.getId() + " already exists.");
            }
        }
        teachers.add(teacher);
    }

    public List<Teacher> getAllTeachers() {
        return new ArrayList<>(teachers);
    }

    public void updateTeacher(String id, String newName, String newEmail, TeacherPosition position) {
        for (Teacher t : teachers) {
            if (t.getId().equals(id)) {
                t.setName(newName);
                t.setEmail(newEmail);
                t.setPosition(position);
                return;
            }
        }
        throw new IllegalArgumentException("Teacher not found.");
    }

    public void deleteTeacher(String id) {
        boolean removed = teachers.removeIf(t -> t.getId().equals(id));
        if (!removed) {
            throw new IllegalArgumentException("Teacher not found.");
        }
    }
}
