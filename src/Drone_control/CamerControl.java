package Drone_control;

public class CamerControl extends Control{
    CamerControl(int battery_level){
        super(battery_level);
    }
    @Override
    public void base_controller(){
        super.base_controller();
        System.out.println("Camera Mode Activated: Recording at 4K.");
    }
}
