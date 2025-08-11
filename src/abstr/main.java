package abstr;

public class main {
    public static void main(String[] args) {
        son s=new son("y");
        daughter d=new daughter("yash");
        parent s1=new son("Y");
        parent d1=new daughter("Yash");
        s.job();
        s1.name();
        d.job();
        d1.name();
        parent.helll();
    }
}
