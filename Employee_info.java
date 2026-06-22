public class Employee_info {
    static class Employee{
        protected String name;
        protected int employeeid;
        protected double salary;

        public Employee(String name, int employeeid,double salary){
            this.name=name;
            this.employeeid=employeeid;
            this.salary= salary;
        }
        public void displaydetails(){
            System.out.println("     Employee information     ");
            System.out.println(" Employee name: "+name);
            System.out.println(" Employeeid: "+employeeid);
            System.out.println("Employee salary: Rs. "+salary);

        }
    }
    static class Teacher extends Employee{
        private String subject;
        private String designation;
        public Teacher(String name,int employeeid, double salary, String subject, String designation) {
            super(name, employeeid, salary);
            this.subject = subject;
            this.designation = designation;
        }
        @Override
        public void displaydetails(){
            System.out.println("     teaching staff      ");
            super.displaydetails();
            System.out.println("Subject:  "+subject);
            System.out.println("Designation: "+designation);
        }
    }
    static class Administration extends Employee{
        private String department;
        private String role;
        public Administration(String name, int employeeid, double salary, String department,String role){
            super(name, employeeid, salary);
            this.department= department;
            this.role= role;
        }
        @Override
        public void displaydetails(){
            System.out.println("     Administration staff     ");
            super.displaydetails();
            System.out.println("Department:  "+department);
            System.out.println("Role: "+role);

        }
    }
    public static void main(String[]args){
        Teacher t1= new Teacher("Sanju shreastha",25651287,50000,"object-oriented programming","Lecturer");
        Administration a1= new Administration("Aahana pokhrel",1010165,30000,"finance", "head accountant");
        t1.displaydetails();
        System.out.println();
        a1.displaydetails();

    }
}
