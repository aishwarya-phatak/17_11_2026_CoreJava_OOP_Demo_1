//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Person p1 = new Person();
    Person p2 = new Person("Siddhesh","Male","A+",20);

    Employee e1 = new Employee("Prajakta",
            "Female",
            "B+",
            20,
            12341,
            563423.23);
    e1.employeeDetails();

    Employee e2 = new Employee();
    e2.employeeDetails();

    Student s1 = new Student();
    Student s2 = new Student("Pooja",
            "Female",
            "A+",
            23,
            13241,
            4,
            5);

    s1.studentDetails();
    s2.studentDetails();
}