package P4D;

public class Student {
    private String firstName;
    private String lastName;
    private double[] grade;
    
    public Student(){
        firstName = "";
        lastName = "";
        grade = new double[4];
    }
    
    public Student(String initfirstName, String initlastName, double[] initGrade){
        firstName = initfirstName;
        lastName = initlastName;
        grade = initGrade;
    }
    
    public void setfirstName(String firstName){
        firstName = "";
    }
    
    public void setlastName(String lastName){
        lastName = "";
    }
    
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public double getMath(){
        return grade[1];
    }
    public String getLetterGrade(){
        String letterGrade = "";
        if(calcGPA() >= 4.00){
            letterGrade = "A";
        }else{
            if(calcGPA() >= 3.00){
                letterGrade = "B";
            }else{
                if (calcGPA() >= 2.00){
                    letterGrade = "C";
                }else{
                    if(calcGPA() >= 1.00){
                        letterGrade = "D";
                    }else{
                        letterGrade = "F";
                    }
                }
            }
        }
        return letterGrade;
    }
    public double calcGPA(){
        double gradeSum = 0;
        
        for (int i = 0; i < grade.length; i++){  
            gradeSum = gradeSum + grade[i];
        }
        
        return gradeSum / grade.length; 
    }
    
    public String toString(){
        return "Name: " + firstName + lastName + " English: " + grade[0] + " Math: " + grade[1] + " Science: " + grade[2] + " Fine Arts: " + grade[3] + " Social Science: " + grade[4] + " Cumulative GPA: " + calcGPA() + "letter grade: " + getLetterGrade() + "\n"; 
    }
}

