import lang.*;
import java.util.*;
import java.nio.file.*;

public class Shell {
    private static final Interpreter interpreter = new Interpreter();

    public static void main(String[] args) {
        if (args.length > 0) {
            try {
                String code = Files.readString(Path.of(args[0]));
                execute(code, false);
            } catch (Exception e) { System.out.println("File Error: " + e.getMessage()); }
        } else {
            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.print("myopl > ");
                String in = sc.nextLine();
                if (in.equalsIgnoreCase("exit")) break;
                if (!in.isBlank()) execute(in, true);
            }
        }
    }

    private static void execute(String code, boolean printResult) {
        try {
            List<Token> tokens = new Lexer("<src>", code).makeTokens();
            Node ast = new Parser(tokens).parse();
            if (ast != null) {
                Object result = interpreter.visit(ast);
                if (printResult && result != null) System.out.println(result);
            }
        } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
    }
}
