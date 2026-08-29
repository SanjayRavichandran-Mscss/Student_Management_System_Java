import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner Sc = new Scanner(System.in);

        StudentOperations operations = new StudentOperations();

        boolean running = true;

        while (running) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Student");
            System.out.println("3. Search by Rollno");
            System.out.println("4. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = Sc.nextInt();
            Sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String studentName = Sc.nextLine();

                    System.out.print("Enter Roll No: ");
                    String rollNo = Sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Sc.nextInt();
                    Sc.nextLine();

                    System.out.print("Enter Mobile Number: ");
                    String mobileNumber = Sc.next();

                    System.out.print("Enter Total Mark: ");
                    int totalMark = Sc.nextInt();


                    operations.addStudent(
                            studentName,
                            rollNo,
                            age,
                            mobileNumber,
                            totalMark
                    );
                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    operations.viewAllStudents();
                    break;

                case 3:
                    System.out.println("Enter RollNo for Search:");
                    rollNo=Sc.nextLine();
                    operations.searchByRollno(rollNo);
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}