package P4E;

import java.util.*;
public class MusicDownloads
{
    private ArrayList<DownloadInfo> downloadList;

    public MusicDownloads(ArrayList<DownloadInfo> initDownloadList){
        downloadList = initDownloadList;
    }
    
    public DownloadInfo getDownloadInfo(String title){
        
        for(DownloadInfo info : downloadList){
            if(info.getTitle().equals(title)){
                return info;
            }    
        }
        return null;
    }
    public void updateDownloads(List<String> titles){
        for(String title : titles){
            DownloadInfo info = getDownloadInfo(title);
            if (info != null){
                info.incrementTimesDownloaded();
            }else{
                downloadList.add(new DownloadInfo(title));
            }
            
        }
    }
        
    public String toString() {
        String toStringInfo = "";
        for (DownloadInfo i: downloadList) {
            toStringInfo += i + "\n";
        }
        return toStringInfo;
    }
}
