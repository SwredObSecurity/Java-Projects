//Java For Dummies Listing 10-6: Two Meanings for Mars
import static java.lang.System.out;

public class EnglishSpeakingWorld {
    String mars = " red planet";
    void visitPensylvania() {
        out.println("visitPA is running");
        String mars = " Janine's home town";

        out.println(mars);
        out.println(this.mars);
    }
}
