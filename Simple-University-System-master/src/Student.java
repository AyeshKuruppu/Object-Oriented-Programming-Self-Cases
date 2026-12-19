public class Student {

    //  Student Details
    private final String registrationNumber;
    private final String universityName;
    private String name;
    private int marks;
    static int studentCount = 100;

    // getters
    public String getRegistrationNumber(){
        return registrationNumber;
    }

    public String getUniversityName(){
        return universityName;
    }

    public String getName(){
        return name;
    }

    public int getMarks(){
        return marks;
    }


    // Setters
    public String setStudentName(String name){
        return this.name = name;
    }

    public int setStudentMarks(int marks){
        if(marks >= 0 && marks <= 100){
            return this.marks = marks;
        }else{
            System.out.println("Invalid Marks");
            return this.marks = 0;
        }
    }


    // Default Constructures
    Student(){
        this.registrationNumber = "null";
        this.universityName = "null";
        this.name = "null";
        this.marks = 0;
    }

    // Parameterized Constructures
    Student(String registrationNumber, String universityName, String name, int marks){
        this.registrationNumber = registrationNumber;
        this.universityName = universityName;
        this.name = name;
        this.marks = marks;
    }

    public String calculateGrade(int marks){
        if(marks >= 0 && marks <= 100){
            if(marks >= 0 && marks <= 34){
                return "F";
            }else if(marks >= 35 && marks <= 54){
                return "S";
            }else if(marks >= 55 && marks <= 64){
                return "C";
            }else if(marks >= 65 && marks <= 74){
                return "B";
            }else if(marks >= 75 && marks <= 100){
                return "A";
            }
        }else{
            System.out.println("Invalid Marks");
            return "Invalid Marks";
        }
        return " ";
    }

    public void displayStudentDetails(){
        System.out.println("<---------- Display Student Details ---------->");
        System.out.println("Registration Number : " + registrationNumber);
        System.out.println("University Name     : " + universityName);
        System.out.println("Name                : " + name);
        System.out.println("Marks               : " + marks);
    }

}
