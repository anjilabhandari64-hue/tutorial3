class Attendance {
    int attended, total;
    Attendance(int attended, int total) {
        this.attended=attended;
        this.total=total;
    }
    double calculateAttendance() {
        return (attended*100.0)/total;
    }
    void display() {
        System.out.printf("Attendance: %.2f%%%n", calculateAttendance());
    }
}
class EngineeringAttendance extends Attendance {
    EngineeringAttendance(int a, int t) {
        super(a,t);
    }
    @Override double calculateAttendance() {
        System.out.print("[Engineering - Min 75%] ");
        return super.calculateAttendance();
    }
}
class MedicalAttendance extends Attendance {
    MedicalAttendance(int a, int t) {
        super(a,t);
    }
    @Override double calculateAttendance() {
        System.out.print("[Medical - Min 80%] ");
        return super.calculateAttendance();
    }
}
public class AttendanceMain {
    public static void main(String[] args) {
        Attendance eng = new EngineeringAttendance(38,50);
        Attendance med = new MedicalAttendance(44,50);
        eng.display();
        med.display();
    }
}