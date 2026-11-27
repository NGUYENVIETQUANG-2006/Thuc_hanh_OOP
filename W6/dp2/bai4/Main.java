interface AudioPlayable { void playAudio(String file); }
interface VideoPlayable { void playVideo(String file); }
class AudioPlayer implements AudioPlayable {
    public void playAudio(String file) { System.out.println("Playing audio: " + file); }
}
class VideoPlayer implements VideoPlayable {
    public void playVideo(String file) { System.out.println("Playing video: " + file); }
}
class MediaPlayer {
    private final AudioPlayable audio;
    private final VideoPlayable video;
    MediaPlayer(AudioPlayable audio, VideoPlayable video) { this.audio = audio; this.video = video; }
    void playAudio(String file) { audio.playAudio(file); }
    void playVideo(String file) { video.playVideo(file); }
}

public class Main {
    public static void main(String[] args) {
        MediaPlayer player = new MediaPlayer(new AudioPlayer(), new VideoPlayer());
        player.playAudio("song.mp3");
        player.playVideo("movie.mp4");
    }
}
