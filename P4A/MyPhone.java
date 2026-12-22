package P4A;
public class MyPhone{
    private String color;
    private double memoryCap;
    private Song[] songs;
    
    public MyPhone(){
        color = "";
        memoryCap = 0;
        songs = null;
    }
    
    public MyPhone(String initcolor, double initmemoryCap, Song[] initsongs){
        color = initcolor;
        memoryCap = initmemoryCap;
        songs = initsongs; 
    }
    
    public void deleteAllSong(){
        for(int i = 0; i < songs.length; i++){
            songs[i] = null;
        }
    }
    
    public String toString(){
        String playTime = "";
        for(int i = 0; i < songs.length; i++){
            playTime += songs[i].getLengthInSecs();
        }
        
        return ": phone color: " + color + ": memory capacity: " + memoryCap + " GB: Song Length in Seconds: " + playTime;
    }
}