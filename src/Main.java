//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Person p1 = new Person();
    Person p2 = new Person("Siddhesh","Male","A+",20);

    p1.displayDetails();
    p2.displayDetails();

    Employee e1 = new Employee("Prajakta",
            "Female",
            "B+",
            20,
            12341,
            563423.23);
    e1.displayDetails();

    Employee e2 = new Employee();
    e2.displayDetails();

    Student s1 = new Student();
    Student s2 = new Student("Pooja",
            "Female",
            "A+",
            23,
            13241,
            4,
            5);

    s1.displayDetails();
    s2.displayDetails();
}