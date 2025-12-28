package AITU.models;

import AITU.interfaces.IStudyable;
import AITU.interfaces.IWorkable;

public class Employee extends Human implements IWorkable, IStudyable {

    private String position;
    private float salary;

    public static String companyName = "Tech Corp";

    public Employee(int age, String name, boolean isMale, String position, float salary) {
        super(age, name, isMale);
        this.position = position;
        this.salary = salary;
    }

    @Override
    public void introduce() {
        System.out.println("Hi, my name is " + name + ", I work as " + position);
    }

    @Override
    public void work() {
        System.out.println(name + " is working");
    }

    @Override
    public double calculateSalary() {
        return salary;
    }

    @Override
    public void study() {
        System.out.println(name + " is studying part-time");
    }

    @Override
    public double calculateGPA() {
        return 0.0;
    }

    @Override
    public String getRole() {
        return "Employee";
    }
}
