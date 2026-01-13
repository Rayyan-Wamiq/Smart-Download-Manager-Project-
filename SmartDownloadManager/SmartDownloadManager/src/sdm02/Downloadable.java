package sdm02;

import java.net.URL;

public abstract class Downloadable {
    protected URL url;
    protected String fileName;
    protected long fileSize;
    protected long downloaded;
    protected DownloadStatus status;

    public Downloadable(URL url, String fileName) {
        this.url = url;
        this.fileName = fileName;
        this.status = DownloadStatus.PENDING;
        this.downloaded = 0;
        this.fileSize = -1;
    }

    public String getFileName() { return fileName; }
    public long getFileSize() { return fileSize; }
    public long getDownloaded() { return downloaded; }
    public DownloadStatus getStatus() { return status; }

    public float getProgress() {
        if (fileSize <= 0) return 0;
        return ((float) downloaded / fileSize) * 100;
    }

    public abstract void startDownload();
}

