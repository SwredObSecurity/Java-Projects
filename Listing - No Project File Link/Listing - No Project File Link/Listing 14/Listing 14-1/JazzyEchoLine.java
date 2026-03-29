import java.util.Scanner;
import static java.lang.System.out;

public class JazzyEchoLine {

public static void main(String[]args) {
var keyboard = new Scanner(System.in);
String lineIn;

lineIn = keyboard.nextLine();
out.println(lineIn);

keyboard.close();
}
}