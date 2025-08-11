package extending_interface_by_interfce;

public class Main {
    public static void main(String[] args) {
        SmartDevice tab=new Tablet();
        tab.powerOn();
        tab.connectInternet();
//        Device tablet2=new Tablet();
//        tablet2.powerOn();
    }
}
