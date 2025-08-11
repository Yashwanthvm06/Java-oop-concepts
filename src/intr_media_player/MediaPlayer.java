package intr_media_player;

public interface MediaPlayer {
    void play();

    default void stop() {
        System.out.println("Stopping media....");
    }

    static void displayInfo(){
        System.out.println("This is a basic Media Player");
    }
}
