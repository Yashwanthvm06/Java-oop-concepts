package Drone_control;

public class Main {
    public static void main(String[] args) {
        System.out.println("Flight Control:");
        FlightControl fc=new FlightControl(85);
        fc.system_check();
        fc.base_controller();
        System.out.println();
        System.out.println("Camera Control:");
        CamerControl cc=new CamerControl(85);
        cc.system_check();
        cc.base_controller();
    }
}
