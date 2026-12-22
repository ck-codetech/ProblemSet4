package P4E;

import java.util.*;

public class MusicDownloadsDriver {
    public static void main(String[] args) {
        ArrayList<DownloadInfo> downloadArr = new ArrayList<DownloadInfo>();
        downloadArr.add(new DownloadInfo("Hey Jude"));
        downloadArr.add(new DownloadInfo("Soul Sister"));
        downloadArr.add(new DownloadInfo("Aqualung"));
        downloadArr.add(new DownloadInfo("Happy Birthday"));
        downloadArr.add(new DownloadInfo("Baby Shark"));
        
        MusicDownloads downloads = new MusicDownloads(downloadArr);
        
        List<String> bTest = new ArrayList<String>();
        bTest.add("Hey Jude");
        bTest.add("Theme Song");
        bTest.add("Skibidi Toilet");
        bTest.add("Hey Jude");
        bTest.add("Theme Song");
        bTest.add("Soul Sister");
        
        System.out.println("If correct, output Aqualung: " + downloads.getDownloadInfo("Aqualung").getTitle());
        System.out.println("If correct, output true: " + (downloads.getDownloadInfo("Aqualungs") == null));
        
        downloads.updateDownloads(bTest);
        System.out.println("If correct, output true: " + downloads.toString().equals("title: Hey Jude, timesDownloaded: 3\ntitle: Soul Sister, timesDownloaded: 2\ntitle: Aqualung, timesDownloaded: 1\ntitle: Happy Birthday, timesDownloaded: 1\ntitle: Baby Shark, timesDownloaded: 1\ntitle: Theme Song, timesDownloaded: 2\ntitle: Skibidi Toilet, timesDownloaded: 1\n"));
    }
}
