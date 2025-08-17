package Drone_control;

public class Control extends Drone{
    Control(int battery_level){
        super(battery_level);
    }

    public void base_controller(){
        System.out.println("Executing base control sequence...");
    }
}
