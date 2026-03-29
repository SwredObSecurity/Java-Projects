package lang;
import java.util.*;

public class Parser {
    private List<Token> tokens;
    private int idx = -1;
    private Token current;

    public Parser(List<Token> tokens) { this.tokens = tokens; advance(); }
    private void advance() { idx++; current = (idx < tokens.size()) ? tokens.get(idx) : null; }

    public Node parse() {
        List<Node> statements = new ArrayList<>();
        Position start = current != null ? current.posStart() : null;
        while (current != null) {
            Node stmt = expr();
            if (stmt != null) statements.add(stmt);
        }
        return new BlockNode(statements, start, (statements.isEmpty() ? start : statements.get(statements.size()-1).posEnd()));
    }

    private Node expr() {
        if (current != null && current.type().equals("KEYWORD")) {
            String val = (String) current.value();
            if (val.equals("VAR")) { advance(); Token n = current; advance(); advance(); return new VarAssignNode(n, expr()); }
            if (val.equals("IF")) return ifExpr();
            if (val.equals("FOR")) return forExpr();
            if (val.equals("WHILE")) return whileExpr();
            if (val.equals("RETURN")) { Position s = current.posStart(); advance(); Node v = expr(); return new ReturnNode(v, s, v.posEnd()); }
        }
        return binOp(this::compExpr, List.of("PLUS", "MINUS"));
    }

    private Node ifExpr() {
        advance(); Node cond = expr(); if (current != null && current.value().equals("THEN")) advance();
        Node thenCase = expr(); Node elseCase = null;
        if (current != null && current.value().equals("ELSE")) { advance(); elseCase = expr(); }
        return new IfNode(cond, thenCase, elseCase);
    }

    private Node forExpr() {
        advance(); Token var = current; advance(); advance(); Node start = expr();
        advance(); Node end = expr(); Node step = new NumberNode(new Token("INT", 1.0, current.posStart(), current.posEnd()));
        if (current != null && current.value().equals("STEP")) { advance(); step = expr(); }
        if (current != null && current.value().equals("THEN")) advance();
        return new ForNode(var, start, end, step, expr());
    }

    private Node whileExpr() {
        advance(); Node cond = expr(); if (current != null && current.value().equals("THEN")) advance();
        return new WhileNode(cond, expr());
    }

    private Node compExpr() { return binOp(this::term, List.of("EE", "NE", "LT", "LTE", "GT", "GTE")); }
    private Node term() { return binOp(this::factor, List.of("MUL", "DIV")); }

    private Node factor() {
        Node res = atom();
        while (current != null && current.type().equals("LPAREN")) {
            advance(); List<Node> args = new ArrayList<>();
            if (!current.type().equals("RPAREN")) { args.add(expr()); while (current.type().equals("COMMA")) { advance(); args.add(expr()); } }
            Position end = current.posEnd(); advance();
            res = new CallNode(res, args, res.posStart(), end);
        }
        return res;
    }

    private Node atom() {
        if (current == null) return null;
        if (current.type().equals("KEYWORD")) {
            if (current.value().equals("FUN")) return funDef();
            if (current.value().equals("BEGIN")) {
                Position s = current.posStart(); advance(); List<Node> stmts = new ArrayList<>();
                while (current != null && !current.value().equals("END")) { stmts.add(expr()); }
                Position e = current.posEnd(); advance(); return new BlockNode(stmts, s, e);
            }
        }
        if (current.type().equals("STRING")) { Token t = current; advance(); return new StringNode(t); }
        if (current.type().equals("INT") || current.type().equals("FLOAT")) { Token t = current; advance(); return new NumberNode(t); }
        if (current.type().equals("IDENTIFIER")) { Token t = current; advance(); return new VarAccessNode(t); }
        if (current.type().equals("LPAREN")) { advance(); Node n = expr(); if(current != null && current.type().equals("RPAREN")) advance(); return n; }
        if (current.type().equals("LSQUARE")) return listExpr();
        return null;
    }

    private Node listExpr() {
        Position s = current.posStart(); advance(); List<Node> elements = new ArrayList<>();
        if (!current.type().equals("RSQUARE")) {
            elements.add(expr()); while (current.type().equals("COMMA")) { advance(); elements.add(expr()); }
        }
        Position e = current.posEnd(); advance(); return new ListNode(elements, s, e);
    }

    private Node funDef() {
        advance(); Token name = null; if (current.type().equals("IDENTIFIER")) { name = current; advance(); }
        advance(); List<Token> args = new ArrayList<>();
        if (current.type().equals("IDENTIFIER")) { args.add(current); advance(); while (current.type().equals("COMMA")) { advance(); args.add(current); advance(); } }
        if (current != null && current.type().equals("RPAREN")) advance();
        if (current != null && current.type().equals("ARROW")) advance();
        return new FunDefNode(name, args, expr());
    }

    private Node binOp(java.util.function.Supplier<Node> func, List<String> ops) {
        Node left = func.get();
        while (current != null && ops.contains(current.type())) { Token op = current; advance(); left = new BinOpNode(left, op, func.get()); }
        return left;
    }
}
