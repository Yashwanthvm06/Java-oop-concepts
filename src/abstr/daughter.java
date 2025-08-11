package abstr;

public class daughter extends parent {
    public daughter(String father) {
        super(father);
        System.out.println("father name is :"+father);
    }

    @Override
    void name() {
        System.out.println("my name is yashwanthini");
    }
    @Override
    void job() {
        System.out.println("I am busy at scrolling shorts");
    }

}
