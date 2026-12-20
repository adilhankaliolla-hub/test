package university;

public class Teacher {
    private String firstname;
    private String secondname;
    private String groups;
    private String discipline;

    public Teacher() {

    }

    public Teacher(String firstname, String secondname, String groups, String discipline) {
        this.firstname = firstname;
        this.secondname = secondname;
        this.groups = groups;
        this.discipline = discipline;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getFirstname() {
        return this.firstname;
    }

    public void setSecondname(String secondname) {
        this.secondname = secondname;
    }

    public String getSecondname() {
        return this.secondname;
    }

    public void setDiscipline(String discipline) {
        this.discipline = discipline;
    }

    public String getDiscipline() {
        return this.discipline;
    }
    public void setGroups(String groups) {
        this.groups = groups;
    }
    public String getGroups() {
        return this.groups;
    }
    public String getFullName() {
        return firstname + " " + secondname;
    }
    public void changeGroup(String newGroup) {
        this.groups = newGroup;
    }

}