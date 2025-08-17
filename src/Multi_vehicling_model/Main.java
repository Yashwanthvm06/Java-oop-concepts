package Multi_vehicling_model;

public class Main {
    public static void main(String[] args) {
//        Multi_vehicle mv=new Multi_vehicle("Tata","Tata ev - 19800 ",2025);
//        mv.vehicle();
//        Car car=new Car("Tata","Tata ev - 19800 ",2025,4);
//        car.vehicle();
//        Motor_cycle motorCycle=new Motor_cycle("Ninja","Ktm-900",2024,5);
//        motorCycle.vehicle();

        Multi_vehicle[] multi=new Multi_vehicle[3];
        multi[0]=new Car("Tata","Tata ev - 19800 ",2025,4);
        multi[1]=new Motor_cycle("Ninja","Ktm-900",2024,5);
        multi[2]=new Truck("Ford", "F-150", 2020, 1.5f);
        for(Multi_vehicle v:multi)
        {
            v.vehicle();
            System.out.println();
        }
    }
}
