class Student2 {
    private static int counter = 1000;
    private int studentId;
    private String name;
    Student2(String name) { this.name=name; this.studentId=++counter; }
    void display() { System.out.println("ID: "+studentId+" | Name: "+name); }
}
public class UniqueIdMain {
    public static void main(String[] args) {
        Student2 s1 = new Student2("Anjila");
        Student2 s2 = new Student2("Ram");
        Student2 s3 = new Student2("Sita");
        s1.display(); s2.display(); s3.display();
    }
}