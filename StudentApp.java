import java.util.Scanner;

class StudentRecord {
    int studentID;
    String name;
    String course;

    StudentRecord(int studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    void displayInfo() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Student Name: " + name);
        System.out.println("Student Course: " + course);
    }
}

class StudentApp { 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the student ID: ");
        int studentID = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter the student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter the student course: ");
        String course = scanner.nextLine();

        StudentRecord studRec = new StudentRecord(studentID, name, course);
        studRec.displayInfo();

        scanner.close();
    }
}
