
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " " + age);
    }
}

class Student extends Person {
    int roll;
    String dept;

    Student(String n, int a, int r, String d) {
        super(n, a);
        roll = r;
        dept = d;
    }

    void display() {
        super.display();
        System.out.println(roll + " " + dept);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesis;

    GraduateStudent(String n, int a, int r, String d,
                    double c, String t) {
        super(n, a, r, d);
        cgpa = c;
        thesis = t;
    }

    String result() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();
        System.out.println(cgpa + " " + thesis);
        System.out.println(result());
    }
}

public class student {
    public static void main(String[] args) {
        GraduateStudent s1 = new GraduateStudent(
            "Arun", 23, 101, "CSE", 9.2, "Cyber Security");

        GraduateStudent s2 = new GraduateStudent(
            "Kumar", 24, 102, "IT", 7.5, "Cloud");

        GraduateStudent s3 = new GraduateStudent(
            "Ravi", 25, 103, "ECE", 6.5, "AI");

        s1.display();
        s2.display();
        s3.display();
    }
}
