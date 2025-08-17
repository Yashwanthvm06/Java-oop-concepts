package Drone_control;

public class Drone {
    int batter_level;
    Drone(int batter_lvl)
    {
        this.batter_level=batter_lvl;
    }
    public void system_check(){
        System.out.println("Drone ready has battery level of : "+batter_level+"%.");
    }
}
