package task;

public class Guitar implements Playable {
    @Override
    public void play()
    {
        System.out.println("Strumming the guitar...");
    }
    @Override
    public void tune()
    {
        System.out.println("Tuning the guitar strings...");
    }
}
