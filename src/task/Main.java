package task;

public class Main {
    public static void main(String[] args) {
        Playable pla=new Drum();
        Playable pli=new Guitar();
        Playable pia=new Piano();
//        pla.play();;
//        pli.play();
//        pia.play();
        Playable[] instruments={pla,pli,pia};
        for(Playable instrument : instruments)
        {
            instrument.play();
            instrument.tune();
            System.out.println("------------------------------");
        }
    }
}
