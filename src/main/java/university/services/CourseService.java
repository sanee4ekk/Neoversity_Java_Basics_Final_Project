package university.services;

import university.entities.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        for (Course c : courses) {
            if (c.getId().equals(course.getId())) {
                throw new IllegalArgumentException("Course with ID " + course.getId() + " already exists.");
            }
        }
        courses.add(course);
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public void updateCourse(String id, String newTitle, int newCredits, String newTeacherId) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                c.setTitle(newTitle);
                c.setCredits(newCredits);
                c.setTeacherId(newTeacherId);
                return;
            }
        }
        throw new IllegalArgumentException("Course not found.");
    }

    public void deleteCourse(String id) {
        boolean removed = courses.removeIf(c -> c.getId().equals(id));
        if (!removed) {
            throw new IllegalArgumentException("Course not found.");
        }
    }

    public List<Course> filterByTeacher(String teacherId) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (teacherId.equals(c.getTeacherId())) {
                result.add(c);
            }
        }
        return result;
    }

    public List<Course> filterByCredits(int credits) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCredits() == credits) {
                result.add(c);
            }
        }
        return result;
    }
}
