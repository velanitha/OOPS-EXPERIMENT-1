// File name: StudentDemo.java

// Define a class named Student
class Student {
    // Member variables (also called instance variables)
    String name;
    int rollNumber;
    double marks;

    // Member function to display student details
    void displayDetails() {
        System.out.println("Student Details:");
        System.out.println("Name       : " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks      : " + marks);
    }
}

// Main class to test the Student class
public class StudentDemo {
    public static void main(String[] args) {
        // Create an object of Student
        Student student1 = new Student();

        // Assign values to member variables
        student1.name = "Anitha";
        student1.rollNumber = 101;
        student1.marks = 92.5;

        // Call the member function using the object
        student1.displayDetails();
    }
}
