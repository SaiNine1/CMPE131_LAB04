package Q1_Adapter;
public class main {
    public static void main(String[] args) {
        AudioPlayer audioPlayer = new AudioPlayer();

        audioPlayer.play("mp3", "beyond the horizon.mp3");
        audioPlayer.play("mp4", "alone.mp4");
        audioPlayer.play("vic", "far far away.vic");
        audioPlayer.play("avi", "mind me.avi");
    }
}
