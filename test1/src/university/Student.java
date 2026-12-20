package university;

public class Student {
    private String firstname;
    private int age;
    private String secondname;
    private boolean studies;
    private String group;
    private double gpa;
    private static int studentCount = 0;
    public Student() {
        studentCount++;
    }

    public Student(String firstname, String secondname, int age, boolean studies, String group) {
        this.firstname = firstname;
        this.age = age;
        this.secondname = secondname;
        this.studies = studies;
        this.group = group;
        setGpa(gpa);
        studentCount++;
    }

    public Student(String name, int age, String secondname, boolean studies) {
        this.firstname = name;
        this.age = age;
        this.studies = studies;
        this.secondname = secondname;
        group = "unknown";
        setGpa(gpa);
        studentCount++;
    }

    public Student(String firstname, String secondname, int age, boolean studies, String group, double gpa) {
        this.firstname = firstname;
        this.secondname = secondname;
        this.age = age;
        this.studies = studies;
        this.group = group;
        setGpa(gpa);
        studentCount++;
    }

    public String getGroup() {
        return this.group;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }

    public double getGpa() {
        return this.gpa;
    }

    public String getFullName() {
        return firstname + " " + secondname;
    }

    public void changeGroup(String newGroup) {
        this.group = newGroup;
    }

    public static int getStudentCount() {
        return studentCount;
    }


    public void IsStudent() {
        if (studies == true) {
            System.out.println("You are student");
        }
        else{
            System.out.println("Yoy are not student");
        }
    }

    public void setFirstname(String name) {
        this.firstname = name;
    }

    public String getFirstname() {
        return this.firstname;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void setStudies(boolean studies) {
        this.studies = studies;
    }

    public boolean getStudies() {
        return this.studies;
    }

    public void setSecondname(String secondname) {
        this.secondname = secondname;
    }

    public String getSecondname() {
        return this.secondname;
    }

    public void setGroup(String group) {
        this.group = group;
    }
}