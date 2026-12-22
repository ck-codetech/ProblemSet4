package P4D;
import java.util.*;

public class ClassRosterDriver{
    public static void main(String[] args){
        ArrayList<Student> students = new ArrayList<Student>();
        
        String[] first = new String[5];
        first[0] = "Anthony";
        first[1] = "Bobby";
        first[2] = "Chadwick";
        first[3] = "Derrick";
        first[4] = "Elgin";
        
        String[] last = new String[5];
        last[0] = "Edwards";
        last[1] = "Witt";
        last[2] = "Boseman";
        last[3] = "White";
        last[4] = "Baylor";
        
        
        for(int i = 0; i < first.length; i++){
            double[] grade = new double[5];
            grade[0] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
            grade[1] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
            grade[2] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
            grade[3] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
            grade[4] = (int)((Math.random() * 4.0000001) * 100) / (double)100;
            
            students.add(new Student(first[i], last[i], grade));
        }
        
        ClassRoster history = new ClassRoster("AP World History", students);        
        
        double[] newGrades = {3.85, 3.90, 4.00, 3.75, 3.95};
        history.addStudent(new Student("Frank", "Robinson", newGrades));
        System.out.println(history);
        
    }
}
