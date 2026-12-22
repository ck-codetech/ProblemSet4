package P4E;

public class DownloadInfo
{
    private String title;
    private int timesDownloaded;
    
    public DownloadInfo(String iTitle){
        title = iTitle;
        timesDownloaded = 1;
    }
    
    public String getTitle(){
        return title;
    }
    
    public void incrementTimesDownloaded(){
        timesDownloaded += 1;
    }
    
    public String toString(){
        return "title: " + title + ", " + "timesDownloaded: " + timesDownloaded;
    }
}
