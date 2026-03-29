//Java For Dummies Listing 10-7: Calling the Code of Listing 10-6
import static java.lang.System.out;

public class GetGoing {
    public static void main(String [] args) {
        out.println("main is running");
        var e = new EnglishSpeakingWorld();

        //out.println(mars); cannot resolve symbol
        out.println(e.mars);
        e.visitPensylvania();
    }
}