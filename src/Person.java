//Abstraction, Encapsulation & Inheritance
//Base class

public class Person {
    private String name;
    private String gender;
    private String bloodGroup;
    protected int age;

    Person(){
        IO.println("\nPerson Base class no argument constructor called");
        this.name = "Omkar";
        this.gender = "Male";
        this.bloodGroup = "AB+";
        this.age = 21;
    }

    Person(String name, String gender, String bloodGroup, int age){
        IO.println("\nPerson base class parameterized constructor called");
        this.name = name;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public int getAge() {
        return age;
    }

    void personDetails(){
        IO.println("Person Details : " +
                "\nname : " + name +
                "\ngender : " + gender +
                "\nblood group : " + bloodGroup +
                "\nage : " + age);
    }
}