package Q1_Adapter;
public class Mp4Player implements IMp4Player {
    @Override
    public void playMp4(String fileName) {
        System.out.println("Playing mp4 file. Name: " + fileName);
    }
}
