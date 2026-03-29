package lang;
import java.util.*;

public class Interpreter {
    private Map<String, Object> symbols = new HashMap<>();

    public Interpreter() {
        symbols.put("PRINT", new BuiltInFunctionNode("PRINT"));
        symbols.put("LEN", new BuiltInFunctionNode("LEN"));
    }

    public Object visit(Node node) {
        return switch (node) {
            case NumberNode n -> n.token().value();
            case StringNode s -> s.token().value();
            case ListNode l -> {
                List<Object> res = new ArrayList<>();
                for (Node n : l.elementNodes()) res.add(visit(n));
                yield res;
            }
            case VarAssignNode v -> {
                Object val = visit(v.valueNode());
                symbols.put((String) v.varNameToken().value(), val);
                yield val;
            }
            case VarAccessNode v -> symbols.getOrDefault(v.varNameToken().value(), 0.0);
            case BinOpNode b -> visitBinOp(b);
            case UnaryOpNode u -> visitUnaryOp(u);
            case FunDefNode f -> {
                symbols.put((String) f.varNameToken().value(), f);
                yield null;
            }
            case CallNode c -> executeCall(c);
            case ReturnNode r -> visit(r.nodeToReturn());
            case IfNode i -> {
                if (isTrue(visit(i.condition()))) yield visit(i.thenCase());
                yield i.elseCase() != null ? visit(i.elseCase()) : null;
            }
            case WhileNode w -> {
                while (isTrue(visit(w.condition()))) visit(w.body());
                yield null;
            }
            case ForNode f -> {
                double s = ((Number) visit(f.start())).doubleValue();
                double e = ((Number) visit(f.end())).doubleValue();
                double step = ((Number) visit(f.step())).doubleValue();
                String name = (String) f.varName().value();
                for (double i = s; i <= e; i += step) {
                    symbols.put(name, i);
                    visit(f.body());
                }
                yield null;
            }
            case BlockNode b -> {
                Object last = null;
                for (Node n : b.statements()) last = visit(n);
                yield last;
            }
            case BuiltInFunctionNode bi -> bi;
        };
    }

    private boolean isTrue(Object val) {
        if (val instanceof Double d) return d != 0.0;
        return val != null;
    }

    private Object executeCall(CallNode call) {
        Object callable = visit(call.nodeToCall());
        if (callable instanceof BuiltInFunctionNode bi) {
            if (bi.name().equals("PRINT")) {
                for (Node n : call.argNodes()) System.out.print(visit(n) + " ");
                System.out.println();
                return null;
            }
            if (bi.name().equals("LEN")) return (double) ((List<?>) visit(call.argNodes().get(0))).size();
        }
        FunDefNode def = (FunDefNode) callable;
        Map<String, Object> snap = new HashMap<>(symbols);
        for (int i = 0; i < def.argNameTokens().size(); i++) {
            symbols.put((String) def.argNameTokens().get(i).value(), visit(call.argNodes().get(i)));
        }
        Object res = visit(def.bodyNode());
        symbols = snap;
        return res;
    }

    private Object visitBinOp(BinOpNode b) {
        Object left = visit(b.leftNode());
        Object right = visit(b.rightNode());
        if (b.opToken().type().equals("PLUS") && (left instanceof String || right instanceof String))
            return String.valueOf(left) + String.valueOf(right);
        double l = ((Number) left).doubleValue();
        double r = ((Number) right).doubleValue();
        return switch (b.opToken().type()) {
            case "PLUS" -> l + r;
            case "MINUS" -> l - r;
            case "MUL" -> l * r;
            case "DIV" -> l / r;
            case "EE" -> l == r ? 1.0 : 0.0;
            case "NE" -> l != r ? 1.0 : 0.0;
            case "LT" -> l < r ? 1.0 : 0.0;
            case "GT" -> l > r ? 1.0 : 0.0;
            default -> 0.0;
        };
    }

    private Double visitUnaryOp(UnaryOpNode u) {
        double val = ((Number) visit(u.node())).doubleValue();
        return u.opToken().type().equals("MINUS") ? -val : val;
    }
}
