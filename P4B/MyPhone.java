package P4B;

import java.util.*;

public class MyPhone{
    private String color;
    private double memoryCap;
    private ArrayList<Song> songLibrary;
    
    public MyPhone(){
        color = "";
        memoryCap = 0;
        songLibrary = null;
    }
    
    public MyPhone(String initcolor, double initmemoryCap, ArrayList<Song> initSongLibrary){
        color = initcolor;
        memoryCap = initmemoryCap;
        songLibrary = initSongLibrary; 
    }
    
    public void deleteAllSong(){
        int size = songLibrary.size();
        
        for(int i = 0; i < size; i++){
            songLibrary.remove(i);
        }
    }
    
    public String toString(){
        String playTime = "";
        for(int i = 0; i < songLibrary.size(); i++){
            playTime += songLibrary.get(i).getLengthInSecs();
        }
        
        return ": phone color: " + color + ": memory capacity: " + memoryCap + " GB: Song Length in Seconds: " + playTime;
    }
}
