public class Course {
    private String courseName;
    private int courseCode;
    private static int totalCourses;

    public Course(String courseName, int courseCode) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        totalCourses++;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCourseCode() {
        return courseCode;
    }

    public static int getTotalCourses() {
        return totalCourses;
    }

}
