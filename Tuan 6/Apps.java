//Nguyên lý ISP: 1 client sẽ không bị ép buộc phải phụ thuộc vào phương thức mà nó không dùng
interface AudioPlayable {
    void playAudio(String file);
}

interface VideoPlayable {
    void playVideo(String file);
}


class AudioPlayer implements AudioPlayable {
    public void playAudio(String file) {
        System.out.println("AudioPlayer đang phát âm thanh: " + file);
    }
}

class VideoPlayer implements VideoPlayable {
    public void playVideo(String file) {
        System.out.println("VideoPlayer đang phát video: " + file);
    }
}

//Nguyên lý DIP:
class MediaPlayer {
    private AudioPlayable audioPlayer;
    private VideoPlayable videoPlayer;

    public MediaPlayer(AudioPlayable audio, VideoPlayable video) {
        this.audioPlayer = audio;
        this.videoPlayer = video;
    }

    public void playAudio(String file) {
        this.audioPlayer.playAudio(file);
    }

    public void playVideo(String file) {
        this.videoPlayer.playVideo(file);
    }
}

public class Apps {
    public static void main(String[] args) {
        AudioPlayable audio = new AudioPlayer();
        VideoPlayable video = new VideoPlayer();

        MediaPlayer player = new MediaPlayer(audio, video);

        player.playAudio("song.mp3");
        player.playVideo("movie.mp4");
    }
}