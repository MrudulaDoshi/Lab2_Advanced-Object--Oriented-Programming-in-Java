package college.students;
import college.students.Student;
public class Student_Testpackage {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("Public Name: " + s.name);
        SubTest st = new SubTest();
        st.showProtected();
        s.displayRollNo();
    }
}
class SubTest extends Student {
    void showProtected() {
        System.out.println("Protected Age: " + age);
    }
}
