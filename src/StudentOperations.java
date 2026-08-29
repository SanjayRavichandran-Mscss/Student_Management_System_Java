import java.util.*;

public class StudentOperations {
private List<Student> students = new ArrayList<>();

private int nextId =1;
public void addStudent(String studentName , String rollNo,int age,String mobileNumber,int totalMark){
Student student = new Student(
        nextId,
        studentName,
        rollNo,
        age,
        mobileNumber,
        totalMark
);

    students.add(student);
    nextId++;
}

public void viewAllStudents(){
    for (Student s : students) {
        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getStudentName());
        System.out.println("Roll No: " + s.getRollNo());
        System.out.println("Age: " + s.getAge());
        System.out.println("Mobile Number: " + s.getMobileNumber());
        System.out.println("Total Mark: " + s.getTotalMark());
        System.out.println("-------------------------");
    }
}

public void searchByRollno(String rollNo){
    boolean found = false;

    for (Student s : students) {
        if(rollNo.equals(s.getRollNo())) {
            System.out.println("ID: " + s.getId());
            System.out.println("Name: " + s.getStudentName());
            System.out.println("Roll No: " + s.getRollNo());
            System.out.println("Age: " + s.getAge());
            System.out.println("Mobile Number: " + s.getMobileNumber());
            System.out.println("Total Mark: " + s.getTotalMark());
            System.out.println("-------------------------");
            found = true;
            break;
        }
    }

    if(!found){
        System.out.println("Roll No not Found");
    }
}

}
