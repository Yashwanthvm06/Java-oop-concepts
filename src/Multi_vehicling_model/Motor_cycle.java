package Multi_vehicling_model;

public class Motor_cycle extends Multi_vehicle{
    int no_of_grs;
    Motor_cycle(String make,String model,int year,int no_of_gears){
        super(make,model,year);
        this.no_of_grs=no_of_gears;
    }
    public void vehicle(){
        System.out.println("This motorcycle of model "+model+" made by "+make+" in the yar of "+year+" has "+no_of_grs+" gears");
    }
}
