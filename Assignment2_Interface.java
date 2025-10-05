interface Printable {
    void print();
}

interface Showable {
    void show();
}

class Student implements Printable, Showable {
    private String name;
    private int roll;
    private double marks;
    Student(String name, int roll, double marks) {
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }

    public void print() {
        System.out.println("Printing Student Details…");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll);
        System.out.println("Marks: " + marks);
    }

    public void show() {
        System.out.println("Showing Student Information...");
        System.out.println("Student " + name + " with Roll No. " + roll + " has scored " + marks + " marks.");
    }
}

public class Assignment2_Interface {
    public static void main(String[] args) {
        Student s1 = new Student("Mrudula", 13, 96.5);
        s1.print();
        s1.show();
    }
}
