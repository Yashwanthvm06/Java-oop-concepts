package Drone_control;

public class FlightControl extends Control{
    FlightControl(int battery_level)
    {
        super(battery_level);
    }
    @Override
    public void base_controller(){
        super.base_controller();
        System.out.println("Flight Mode Activated: Altitude Hold ON.");
    }
}
