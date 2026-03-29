//Java For Dummies Listing 6-4: To Delete or Not to Delete
import static java.lang.System.*;
import java.util.Scanner;
import java.io.File;

public class DeleteEvidence {
    public static void main(String [] args) {
        var evidenceFile = new File("cookedBooks.txt");
        var keyboard = new Scanner(in);
        char reply;

        do {
            out.print("Delete evidence? (y/n)");
            reply = keyboard.findWithinHorizon(".",0).charAt(0);
        } while (reply != 'y' && reply != 'n');
        if (reply == 'y') {
            out.println("Okay, here goes ...");
            evidenceFile.delete();
            out.println("The evidence is has been deleted.");
        } else {
            out.println("Sorry, buddy. Just asking.");
        }
        keyboard.close();
    }
}
