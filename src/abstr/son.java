package abstr;

public class son extends parent {
    public son(String father)
    {
        super(father);
        System.out.println("father name is :"+father);
    }
    @Override
    void name() {
        System.out.println("my name is yashwanth");
    }
    @Override
    void job() {
        System.out.println("I am busy at scrolling shorts");
    }
}
