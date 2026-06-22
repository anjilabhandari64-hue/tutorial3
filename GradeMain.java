interface ResultProcessor {
    String calculateGrade(double marks);
}
class EngineeringDepartment implements ResultProcessor {
    @Override public String calculateGrade(double marks) {
        if(marks>=90) return "A+";
        else if(marks>=80) return "A";
        else if(marks>=70) return "B+";
        else if(marks>=60) return "B";
        else return "F";
    }
}
class ManagementDepartment implements ResultProcessor {
    @Override public String calculateGrade(double marks) {
        if(marks>=85) return "Distinction";
        else if(marks>=70) return "First Division";
        else if(marks>=55) return "Second Division";
        else return "Fail";
    }
}
public class GradeMain {
    public static void main(String[] args) {
        ResultProcessor eng = new EngineeringDepartment();
        ResultProcessor mgmt = new ManagementDepartment();
        System.out.println("Engineering Grade (85): "+eng.calculateGrade(85));
        System.out.println("Management Grade (85): "+mgmt.calculateGrade(85));
    }
}