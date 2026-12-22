package P4D;
import java.util.*;

public class ClassRoster {
    private String course;
    private ArrayList<Student> studentList;
    
    public ClassRoster(){
        course = "";
        studentList = null;
    }
    
    public ClassRoster(String initcourse, ArrayList<Student> initstudentList){
        course = initcourse;
        studentList = initstudentList;
    }
    
    public String studentWithMaxGPA(){
        double maxGPA = 0;
        String s = "";
        for (int i = 0; i < studentList.size(); i++){
            if (studentList.get(i).calcGPA() > maxGPA){
                maxGPA = studentList.get(i).calcGPA();
                s = studentList.get(i).getLastName();
            }
        }
        
        return s;
    }
    
    public int dropStudent(int minGradeLevel){
        int countS = 0;
        for (int i = 0; i < studentList.size(); i++){
            if (studentList.get(i).calcGPA() < 2.00){
                studentList.remove(i);
                countS++;
            }
        }
        return countS;
    }
    
    public void addStudent(Student newStudent){
        studentList.add(newStudent);
 
    }
    
    public String toString(){
        System.out.println(studentList);
        
        return "Name: " + studentList + course;
    }
    
}