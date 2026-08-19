abstract class MediaFile {

    protected String fileName;

    public MediaFile(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }

    // 每種媒體都有自己的處理方式
    public abstract void process();
}


// 可播放
interface Playable {
    void play();
}


// 可壓縮
interface Compressible {
    void compress();
}


// 圖片：不能播放，但可以壓縮
class ImageFile extends MediaFile implements Compressible {

    public ImageFile(String fileName) {
        super(fileName);
    }

    @Override
    public void process() {
        System.out.println("處理圖片：" + fileName);
    }

    @Override
    public void compress() {
        System.out.println("壓縮圖片：" + fileName);
    }
}


// 音訊：可以播放，也可以壓縮
class AudioFile extends MediaFile
        implements Playable, Compressible {

    public AudioFile(String fileName) {
        super(fileName);
    }

    @Override
    public void process() {
        System.out.println("處理音訊：" + fileName);
    }

    @Override
    public void play() {
        System.out.println("播放音訊：" + fileName);
    }

    @Override
    public void compress() {
        System.out.println("壓縮音訊：" + fileName);
    }
}


// 影片：可以播放，也可以壓縮
class VideoFile extends MediaFile
        implements Playable, Compressible {

    public VideoFile(String fileName) {
        super(fileName);
    }

    @Override
    public void process() {
        System.out.println("處理影片：" + fileName);
    }

    @Override
    public void play() {
        System.out.println("播放影片：" + fileName);
    }

    @Override
    public void compress() {
        System.out.println("壓縮影片：" + fileName);
    }
}


public class MediaProcessingSystem {

    public static void main(String[] args) {

        MediaFile[] files = {
            new ImageFile("photo.jpg"),
            new AudioFile("music.mp3"),
            new VideoFile("movie.mp4"),
            new ImageFile("logo.png")
        };

        System.out.println("=== 媒體檔案處理系統 ===");

        for (MediaFile file : files) {

            System.out.println("\n檔案：" + file.getFileName());

            // 所有 MediaFile 都有的功能
            file.process();

            // 有 Playable 能力才播放
            if (file instanceof Playable playable) {
                playable.play();
            } else {
                System.out.println("此檔案不支援播放");
            }

            // 有 Compressible 能力才壓縮
            if (file instanceof Compressible compressible) {
                compressible.compress();
            } else {
                System.out.println("此檔案不支援壓縮");
            }
        }
    }
}