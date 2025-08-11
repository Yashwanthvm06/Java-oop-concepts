package extending_interface_by_interfce;

public class Tablet implements SmartDevice {
    @Override
    public void powerOn() {
        System.out.println("Power on for tablet");
    }

    @Override
    public void connectInternet() {
        System.out.println("Internet connected");
    }
}
