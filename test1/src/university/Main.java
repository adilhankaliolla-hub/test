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
    }
}