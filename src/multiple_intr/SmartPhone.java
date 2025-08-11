package multiple_intr;

public class SmartPhone implements Bluetooth,Wifi {
    @Override
    public void connectBluetooth() {
        System.out.println("Connecting to Bluetooth...");
    }

    @Override
    public void connectWifi() {
        System.out.println("Connecting to WiFi......"
        );
    }
}
