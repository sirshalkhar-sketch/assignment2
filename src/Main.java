package AITU;

import AITU.interfaces.IStudyable;
import AITU.interfaces.IWorkable;
import AITU.models.Employee;
import AITU.models.Human;
import AITU.models.Student;

public class Main {
    public static void main(String[] args) {

        Human h1 = new Employee(30, "Alex", true, "Developer", 3000);
        h1.introduce();

        Employee e1 = new Employee(40, "Bob", true, "Manager", 5000);
        e1.work();
        System.out.println(e1.calculateSalary());

        IWorkable worker = new Employee(28, "John", true, "Tester", 2000);
        worker.work();

        IStudyable studentRef = new Student(20, "Maria", false, "AITU", 3.8f);
        studentRef.study();
        System.out.println(studentRef.calculateGPA());

        Student s1 = new Student(21, "Anna", false, "AITU", 3.5f);
        s1.introduce();
        System.out.println(s1.getUniversity());
    }
}

