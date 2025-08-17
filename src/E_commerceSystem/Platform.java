package E_commerceSystem;

public class Platform {
    String site_name;
    Platform(String site_name){
        this.site_name=site_name;
    }
    public void site_info(){
        System.out.println("Platform: "+site_name);
    }
}
