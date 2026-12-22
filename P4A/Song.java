package P4A;
 

public class Song
{
    private String title;
    private String artist;
    private double cost;
    private int lengthInSecs;
    int min = 0;
    int leftover = 0;
   
    public Song(){
        title =" ";
        artist = " ";
        cost = 0;
        lengthInSecs = 0;
    }
   
    public Song( int initLengthInSecs){
        lengthInSecs= initLengthInSecs;
    }
   
    public String convertToMinSec(){
        int sec = lengthInSecs % 60;
        int min = lengthInSecs / 60;   
       
        String convertToMinSec = " The song length is " + min + " minutes, and " + sec + " seconds";
       
        return convertToMinSec;
    }
   
    public void setlengthInSecs(int setLengthInSecs){
        lengthInSecs = setLengthInSecs;
    }
   
    public int getLengthInSecs(){
        return lengthInSecs;
    }
   
    public String toString(){
        return "seconds: " + lengthInSecs;    
    }
   
   
}
