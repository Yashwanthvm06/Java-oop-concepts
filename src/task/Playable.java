package task;

public interface Playable {
        void play();
        default void tune(){
                System.out.println("Tuning default instrument...");
        }
}
