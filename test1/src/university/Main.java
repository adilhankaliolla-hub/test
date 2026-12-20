package university;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Student student1 = new Student();
        student1.setFirstname("Adilhan");
        student1.setAge(18);
        student1.setSecondname("Kaliolla");
        student1.setStudies(true);

        System.out.println(student1.getFirstname());
        System.out.println(student1.getAge());
        System.out.println(student1.getSecondname());
        System.out.println(student1.getStudies());
        student1.IsStudent();
        System.out.println("===");

        Student student2 = new Student("Albert", 147, "Einstein", false);

        System.out.println(student2.getFirstname());
        System.out.println(student2.getAge());
        System.out.println(student2.getSecondname());
        System.out.println(student2.getStudies());
        student2.IsStudent();
        System.out.println("===");

        Student student3 = new Student("Dilnaz", 19, "Amanzholova", true);

        System.out.println(student3.getFirstname());
        System.out.println(student3.getAge());
        System.out.println(student3.getSecondname());
        System.out.println(student3.getStudies());
        student3.IsStudent();
        System.out.println("===");

        Teacher teacher1 = new Teacher("John", "Smith", "SE-2601", "Calculus");
        System.out.println(teacher1.getFullName());
        System.out.println(teacher1.getDiscipline());
        System.out.println(teacher1.getGroups());
        teacher1.changeGroup("SE-2602");
        System.out.println(teacher1.getGroups());
        System.out.println("===");

        Course course1 = new Course("Calculus", 5, 150000, true);
        System.out.println(course1.getName());
        System.out.println(course1.getCredits());
        System.out.println(course1.getActive());
        System.out.println(course1.getPricePerCredit());
        System.out.println(course1.getPrice());
        course1.changePrice(180000);
        System.out.println(course1.getPrice());
        System.out.println("===");

        System.out.println("Enter GPA:");
        student1.setGpa(scanner.nextDouble());
        System.out.println(student1.getGpa());

        student1.setGroup("SE-2601");
        System.out.println(student1.getGroup());
        student1.changeGroup("SE-2602");
        System.out.println(student1.getGroup());

        Student[] students = {student1, student2, student3};

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].getFullName());
        }

        System.out.println(Student.getStudentCount());
        Teacher teacher2 = new Teacher();
        teacher2.setFirstname("Alan");
        teacher2.setSecondname("Turing");
        teacher2.setGroups("SE-2603");
        teacher2.setDiscipline("ITP");
        System.out.println(teacher2.getFirstname());
        System.out.println(teacher2.getSecondname());
        System.out.println(teacher2.getGroups());
        System.out.println(teacher2.getDiscipline());

        Course course2 = new Course();
        course2.setName("Programming");
        course2.setCredits(5);
        course2.setPrice(120000);
        course2.setActive(true);
        System.out.println(course2.getName());
        System.out.println(course2.getCredits());
        System.out.println(course2.getPrice());
        System.out.println(course2.getActive());


    }
}