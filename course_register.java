import java.util.ArrayList;
public class course_register {
    static class Course{
        private String CourseName;
        private String CourseCode;
        public Course(String CourseName,String Coursecode){
            this.CourseName=CourseName;
            this.CourseCode=Coursecode;
        }
    }
    static class Students{
        private String name;
        ArrayList<Course> courses= new ArrayList<>();
        public Students(String name){
        this.name=name;
        }
        void registerCourse(Course c){
            courses.add(c);
        }
        void displayCourses(){
            System.out.println("courses of "+name);
            for(Course c: courses)
                System.out.println("["+c.CourseCode+"]"+c.CourseName);

        }
    }
    public static void main(String[] args){
        Students s= new Students("Sushan gyawali");
        s.registerCourse(new Course("Object-oriented programming","Bcsnt6033"));
        s.registerCourse(new Course("Operating System","OPS-252"));
        s.registerCourse(new Course("Computer Organization","ECM-383"));
        s.displayCourses();
    }


}
