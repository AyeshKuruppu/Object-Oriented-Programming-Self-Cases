public class GraduateStudents extends Student implements Reportable{

    String researchArea;

    GraduateStudents(String registrationNumber, String universityName, String name, int marks,String researchArea){
        super(registrationNumber,universityName,name,marks);
        this.researchArea = researchArea;
    }

    @Override
    public void displayStudentDetails(){
        super.displayStudentDetails();
        System.out.println("Research Area       : " + researchArea);
    }

    public void generateReport(){
        System.out.println("Generating Student Report !!!");
    }

    public void printReport(){
        System.out.println("Printing Report !!!!!");
    }
}
