import java.util.Scanner;

import static java.lang.System.out;

public class IHopeYouKnowWhatYouAreDoing {
    public static void main(String[]args) {

        var keyboard = new Scanner(System.in);
        char reply;

        do {
            out.print("Reply with Y or N ...  Delete importantData file?");
            reply = keyboard.findWithinHorizon(".", 0).charAt(0);
        } while (reply != 'Y' && reply != 'N');

        if (reply == 'Y') {
            new File("importantData.txt").delete();
            out.println("Deleted!");
        } else {
            out.println("No harm in asking!");
        }
        keyboard.close();
    }

}
