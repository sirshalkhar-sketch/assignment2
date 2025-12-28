package AITU.models;

import AITU.interfaces.IStudyable;

public final class Student extends Human implements IStudyable {

    private final String university;
    private float gpa;

    public Student(int age, String name, boolean isMale, String university, float gpa) {
        super(age, name, isMale);
        this.university = university;
        this.gpa = gpa;
    }

    @Override
    public void introduce() {
        System.out.println("Hi, my name is " + name + ", I study at " + university);
    }

    @Override
    public void study() {
        System.out.println(name + " is studying");
    }

    @Override
    public double calculateGPA() {
        return gpa;
    }

    public final String getUniversity() {
        return university;
    }

    @Override
    public String getRole() {
        return "Student";
    }
}
