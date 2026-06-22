import java.util.Scanner;
class Student{
    private String name;
    private int rollno;
    private String faculty;
    public Student(String name,int rollno, String faculty){
        this.name =name;
        this.rollno = rollno;
        this.faculty=faculty;
    }
    public String getName(){
        return name;
    }
    public int getRollno(){
        return rollno;
    }
    public String getFaculty(){
        return faculty;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }
    public void displayProfile(){
        System.out.println("\n   Student profile    ");
        System.out.println("Name:  "+name);
        System.out.println("Rollno: "+rollno);
        System.out.println("faculty: "+faculty);
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter name: ");
        String name = sc.nextLine();
        System.out.println("Enter rollno: ");
        int rollno = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter faculty: ");
        String faculty = sc.nextLine();
        Student s= new Student(name,rollno,faculty);
        s.displayProfile();
        sc.close();

    }
}