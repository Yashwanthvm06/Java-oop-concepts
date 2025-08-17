package Multi_vehicling_model;

public class Truck extends Multi_vehicle {
    float can_have;
    Truck(String make,String model,int year,float weight)
    {
        super(make,model,year);
        this.can_have=weight;
    }
    @Override
    public void vehicle(){
        System.out.println(model +" modeled truck has produced by "+ make+" in the year of"+year+" and can carry weight of "+can_have+" tons" );
    }

}
