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
        super(name, gender, bloodGrp,age);
        IO.println("\nStudent derived class parameterized constructor called");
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

    @Override
    void displayDetails() {
        super.displayDetails();
        IO.println("\n Student Display Details : " +
                "\n Roll number : " + rollNumber +
                "\n no of assignments : " + noOfAssignments +
                "\n no of assessments : " + noOfAssessments +
                "\n age is : " + age);  //age is protected data member in base class
    }
}