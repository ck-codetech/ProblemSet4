package P4B;
import java.util.ArrayList;

public class SongDriver
{
    public static void main(String[] args)
    {
        Song[] songs = new Song[4];
        
        songs[0] = new Song(1200);
        songs[1] = new Song(1200);
        songs[2] = new Song(1200);
        songs[3] = new Song(1200);
        
        ArrayList<Song> type1 = new ArrayList<>();
        
        type1.add(songs[0]);
        type1.add(songs[1]);
        type1.add(songs[2]);
        type1.add(songs[3]);
        
        MyPhone phone02 = new MyPhone("blue", 35, type1);

        System.out.println(phone02);
        phone02.deleteAllSong();
        
        
        System.out.println(phone02);
        
        
    }
}