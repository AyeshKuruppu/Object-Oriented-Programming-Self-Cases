
public class Main {
    public static void main(String[] args) {

        // Display Student Details
        Student student1 = new Student("2023IT001","OUSL","Nimal",75);
        student1.displayStudentDetails();

        // Display Graduate Student Details
        Student student2 = new GraduateStudents("2023IT010","OUSL","Kamal",85,"Artificial Intelligence");
        student2.displayStudentDetails();

        // calculate Grade
        System.out.println(student1.calculateGrade(50));

        GraduateStudents graduateStudents = new GraduateStudents("2023IT010","OUSL","Kamal",85,"Artificial Intelligence");
        graduateStudents.generateReport();
        graduateStudents.printReport();

        //print total students
        System.out.println("Total Students are ---> " + Student.studentCount);

        int x = 5;
        System.out.println(x++ + ++x);










    }
}