package P4C;


import java.util.*;

public class SchoolsDriver{
    public static void main(String[] args){
        ArrayList<String> collegeList = new ArrayList<String>();
        
        collegeList.add("Stanford");
        collegeList.add("UCLA");
        collegeList.add("PCC");
        collegeList.add("Univeristy of Illinois");
        collegeList.add("Harvard");
        collegeList.add("USC");
        
        System.out.println(collegeList);
        
        for(int i = 0; i < collegeList.size(); i++){
            if (collegeList.get(i).length() == 4){
                collegeList.remove(i);
            } 
        }
        System.out.println(collegeList);
        
        collegeList.add("UCSB");
        collegeList.add("UCSD");
        collegeList.add("Navy");
        
        
        for(int i = collegeList.size() - 1; i >= 0; i--){
            if(collegeList.get(i).length() == 4){
                collegeList.remove(i);
            }
        }
        System.out.println(collegeList);

        
    }

}