package Q1_Adapter;
public class VicPlayer implements IVicPlayer {
    @Override
    public void playVic(String fileName) {
        System.out.println("Playing vic file. Name: " + fileName);
    }
}
