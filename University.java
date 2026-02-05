import java.util.ArrayList;

public class University {
    private ArrayList<Student> students;
    private ArrayList<Course> course;

    public University() {
        this.students = new ArrayList<Student>();
        this.course = new ArrayList<Course>();
    }
    
    public void addStudent(Student student) {
        students.add(student);
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public Student findStudentID(int id) {
        for(Student s : students) {
            if(s.getID() == id) {
                return s;
            }
        } return null;
    }

    public void addCourse(Course courses) {
        course.add(courses);
    }

    public Course findCourseID(int code) {
        for(Course c : course) {
            if(c.getCourseCode() == code) {
                return c;
            }
        } return null;
    }

    public void printAllStudents() {
        for(Student s : students) {
            s.displayInfo();
        }
    }

    public void numallStudents() {
        System.out.println(students.size());
    }

}
