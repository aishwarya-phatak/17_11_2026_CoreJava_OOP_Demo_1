//inheritance in java by using extends keyword

public class Student extends Person{
    private int rollNumber;
    private int noOfAssignments;
    private int noOfAssessments;

    Student(){
        IO.println("\nStudent derived class no argument constructor called");
        this.rollNumber = 12;
        this.noOfAssessments = 3;
        this.noOfAssignments = 5;
    }

    Student(String name, String gender, String bloodGrp, int age ,int rN, int noOfAssessments, int noOfAssignments){
        IO.println("\nStudent derived class parameterized constructor called");
        super(name, gender, bloodGrp,age);
        this.rollNumber = rN;
        this.noOfAssessments = noOfAssessments;
        this.noOfAssignments = noOfAssignments;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public int getNoOfAssignments() {
        return noOfAssignments;
    }

    public void setNoOfAssignments(int noOfAssignments) {
        this.noOfAssignments = noOfAssignments;
    }

    public int getNoOfAssessments() {
        return noOfAssessments;
    }

    public void setNoOfAssessments(int noOfAssessments) {
        this.noOfAssessments = noOfAssessments;
    }

    void studentDetails(){
        IO.println("\n Student Details : "
                + "\n roll number : " + rollNumber
                + "\n no of assessments   : " + noOfAssessments
                + "\n no of assignments : " + noOfAssignments
                + "age is : " + age);       //age is protected in base class
    }
}