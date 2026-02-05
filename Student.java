import java.util.ArrayList;

public class Student extends Person {
    private ArrayList<Course> enrolledCourses;

    public Student(String name, int id) {
        super(name, id);
        this.enrolledCourses = new ArrayList<Course>();
    }

    public void enroll(Course course) {
        for(Course c : enrolledCourses) {
            if(c.getCourseCode() == course.getCourseCode()) {
                System.out.println("Student " + name + " is already enrolled in " + c.getCourseName() + " " + course.getCourseCode());
                return;
            } 
        }
        enrolledCourses.add(course);
    }

    public void drop(Course course) {
        for(Course c : enrolledCourses) {
            if(c.getCourseCode() != course.getCourseCode()) {
                System.out.println("Student " + name + " is not enrolled in " + c.getCourseName() + " " + course.getCourseCode());
                return;
            } 
        }  
        enrolledCourses.remove(course);
        System.out.println("Removed course " + course.getCourseName() + " " + course.getCourseCode());
        
    }

    public ArrayList<Course> getCourse() {
        return enrolledCourses;
    }

    @Override
    public void displayInfo() {
        System.out.println("Name " + name + " ID Numer: " + id);
        System.out.print("Courses enrolled - " );
        
        for(Course c : enrolledCourses) {
            System.out.print(c.getCourseName() + " Course Code: " + c.getCourseCode() + " ");
        }
        System.out.println();
    }

}
