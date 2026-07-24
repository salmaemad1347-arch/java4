public class student {
    public student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }
    String name ;
    int id ;
    double grade ;
    public int showId() {
        return id;
    }

    public String showName() {
        return name;
    }

    public double showGrade() {

        return grade;
    }
    public String gradeStatus() {
        if (grade >= 90) {
            return "Excellent";
        } else if (grade >= 75) {
            return "Very Good";
        } else if (grade >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }
    void introduce() {
        System.out.println("ID: " + id + " - Name: " + name + " - Grade: " + grade+"-"+gradeStatus() );

    }
}
