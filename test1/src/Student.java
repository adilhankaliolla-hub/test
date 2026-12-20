public class Student {
    private String firstname;
    private int age;
    private String secondname;
    private boolean studies;
    private String group;
    private static int studentCount = 0;

    public Student(){
        studentCount++;
    }
    public Student(String firstname, int age,String secondname,boolean studies,String group){
        this.firstname =firstname;
        this.age =age;
        this.secondname=secondname;
        this.studies=true;
        this.group=group;
        studentCount++;
    }
    public Student(String name,String secondname,int age,boolean studies){
        this.firstname =name;
        this.age =age;
        this.studies=studies;
        this.secondname=secondname;
        group="unknown";
        studentCount++;
    }
    public static int getStudentCount() {
        return studentCount;
    }
    public void IsStudent(){
        if(studies==true){
        System.out.println("You are student");}
        else{
            System.out.println("You are not student");
        }
    }
    public void setFirstname(String name){
        this.firstname =firstname;
    }
    public String getFirstname(){
        return this.firstname;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return this.age;
    }
    public void setStudies(boolean studies){
        this.studies=studies;
    }
    public boolean getStudies(){
        return this.studies;
    }
    public void setSecondname(String secondname){
        this.secondname=secondname;
    }
    public String getSecondname(){
        return this.secondname;
    }
    public void setGroup(String group){
        this.group=group;
    }
    public String getGroup(){
        return this.group;
    }


}
