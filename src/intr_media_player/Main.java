package intr_media_player;

public class Main {
    public static void main(String[] args) {
        MediaPlayer ve=new VideoPlayer();
        MediaPlayer au=new AudioPlayer();
        ve.play();
        au.play();
        ve.stop();
        au.stop();
        MediaPlayer.displayInfo();
    }
}
