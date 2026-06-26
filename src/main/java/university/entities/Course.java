package university.entities;

public class Course {
    private String id;
    private String title;
    private int credits;
    private String teacherId;

    public Course(String id, String title, int credits, String teacherId) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Course ID cannot be empty.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Course title cannot be empty.");
        }
        if (credits < 1) {
            throw new IllegalArgumentException("Credits must be at least 1.");
        }
        this.id = id;
        this.title = title;
        this.credits = credits;
        this.teacherId = teacherId;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Course title cannot be empty.");
        }
        this.title = title;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 1) {
            throw new IllegalArgumentException("Credits must be at least 1.");
        }
        this.credits = credits;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    @Override
    public String toString() {
        return "Course[ID: " + id + ", Title: " + title + ", Credits: " + credits + ", TeacherID: " + (teacherId != null ? teacherId : "None") + "]";
    }
}
