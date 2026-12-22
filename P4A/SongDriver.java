package P4A;

public class SongDriver
{
    public static void main(String[] args)
    {
        Song[] songs = new Song[4];
        songs[0] = new Song(1200);
        songs[1] = new Song(1200);
        songs[2] = new Song(1200);
        songs[3] = new Song(1200);
        
        MyPhone phone02 = new MyPhone("blue", 35, songs);

        System.out.println(phone02);
        phone02.deleteAllSong();
        
        
        System.out.println(phone02);
        
        
    }
}