public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", 21);
        Student s2 = new Student("Ahmad", 20);
        Course c1 = new Course("Math", 11);
        Course c2 = new Course("English", 12);
        Course c3 = new Course("History", 13);
        University u1 = new University();

        u1.addStudent(s1);
        u1.addStudent(s2);
        u1.addCourse(c1);
        u1.addCourse(c2);
        u1.addCourse(c3);
        s1.enroll(c1);
        s1.enroll(c2);
        s2.enroll(c1);
        s2.enroll(c3);
        u1.printAllStudents();

        int total = Course.getTotalCourses();
        System.out.println("Total courses " + total);
        s1.enroll(c1);
        s1.drop(c3);

        Student found = u1.findStudentID(21);
        if(found != null) {
            found.displayInfo();
        }
        u1.removeStudent(s2);
        Student found2 = u1.findStudentID(20);
        System.out.println("Attempting to find student");
        if (found2 != null) {
            found2.displayInfo();
        } else {
            System.out.println("Student not found");
        }
    }
    
}
