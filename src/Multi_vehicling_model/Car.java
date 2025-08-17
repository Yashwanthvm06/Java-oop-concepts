package Multi_vehicling_model;

public class Car extends Multi_vehicle{
    int no_of_doors;
    Car(String make,String model,int year,int doors){
        super(make,model,year);
this.no_of_doors=doors;
    }

    @Override
    public void vehicle() {
        System.out.println("It's a "+model+"of brand "+make+ "produced in year of "+year+" with "+no_of_doors+" doors");
    }
}
