//inheritance in java by using extends keyword

public class Employee extends Person{
    private int employeeId;
    private double employeeSalary;

    Employee(){
        IO.println("\nEmployee derived class no argument constructor called");
        this.employeeId = 12341;
        this.employeeSalary = 45646.424;
    }

    Employee(String name, String gender, String bloodGrp, int age, int empId, double empSalary){
        super(name, gender,bloodGrp,age);
        IO.println("\nEmployee derived class parameterized constructor called");
        this.employeeId = empId;
        this.employeeSalary = empSalary;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeSalary(double employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public double getEmployeeSalary() {
        return employeeSalary;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        IO.println("\n Employee Details : "
                + "\n employee id : " + employeeId
                + "\n employee salary : " + employeeSalary
                + "\n age is : " + age);        //age is protected in base class
    }
}