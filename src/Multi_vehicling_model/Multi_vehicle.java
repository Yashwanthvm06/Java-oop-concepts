package Multi_vehicling_model;

public class Multi_vehicle {
    String make;
    String model;
    int year;
    Multi_vehicle(String maked,String models,int yearofmake){
this.make=maked;
this.model=models;
this.year=yearofmake;
    }
    public void vehicle(){
        System.out.println(year + " " + make + " " + model);
    }
}
