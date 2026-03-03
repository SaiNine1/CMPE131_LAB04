package Q1_Adapter;

public class MediaAdapter {
    private IMp4Player mp4Player;
    private IVicPlayer vicPlayer;

    public MediaAdapter(String audioType) {
        if (audioType.equalsIgnoreCase("mp4")) {
            mp4Player = new Mp4Player();
        } else if (audioType.equalsIgnoreCase("vic")) {
            vicPlayer = new VicPlayer();
        }
    }

    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("mp4")) {
            mp4Player.playMp4(fileName);
        } else if (audioType.equalsIgnoreCase("vic")) {
            vicPlayer.playVic(fileName);
        }
    }
}
