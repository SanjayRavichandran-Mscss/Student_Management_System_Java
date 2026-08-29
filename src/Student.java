public class Student {
    private int id;
    private String studentName;
    private String rollNo;
    private int age;
    private String mobileNumber;
    private int totalMark;

    Student(int id,String studentName,String rollNo,int age,String mobileNumber,int totalMark){
        this.id = id;
        this.studentName = studentName;
        this.rollNo = rollNo;
        this.age = age;
        this.mobileNumber = mobileNumber;
        this.totalMark = totalMark;
    }

    public int getId(){ return id; }
    public String getStudentName(){ return studentName; }
    public String getRollNo(){ return rollNo;}
    public int getAge(){ return age;}
    public String getMobileNumber(){return mobileNumber;}
    public int getTotalMark(){return totalMark;}
}
