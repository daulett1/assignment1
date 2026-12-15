public class Student {
    private String name;
    private int ID;
    private String major;
    private double gpa;
    private int credits;

    public Student(String StudentName, int StudentId, String StudentMajor) {
        name = StudentName;
        ID = StudentId;
        major = StudentMajor;
        gpa = 0.0;
        credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
public void addCredits(int c){
        if ( c > 0){
            credits +=c;
        }
}
public void updateGPA (double newGPA) {
        if (newGPA >= 0.0 && newGPA <= 4.0){
            gpa = newGPA;
        }
}
public boolean isHonors(){
        return gpa >=3.5;
}

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", ID=" + ID +
                ", major='" + major + '\'' +
                ", gpa=" + gpa +
                ", credits=" + credits +
                '}';
    }
}