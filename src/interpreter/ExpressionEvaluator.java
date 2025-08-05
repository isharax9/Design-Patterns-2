package interpreter;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Arrays; // For FunctionExpression arguments list

public class ExpressionEvaluator {

    // --- 1. TokenType Enum ---
    public enum TokenType {
        NUMBER,         // e.g., 10, 3.14
        PLUS,           // +
        MINUS,          // -
        MULTIPLY,       // *
        DIVIDE,         // /
        LPAREN,         // (
        RPAREN,         // )
        FUNCTION,       // e.g., sqrt, sin, cos
        EOF             // End of File/Expression
    }

    // --- 2. Token Class ---
    public static class Token {
        public final TokenType type;
        public final String value; // For NUMBER, FUNCTION, might be null for others

        public Token(TokenType type, String value) {
            this.type = type;
            this.value = value;
        }

        public Token(TokenType type) {
            this(type, null);
        }

        @Override
        public String toString() {
            if (value != null) {
                return "Token{" + type + ", '" + value + "'}";
            }
            return "Token{" + type + "}";
        }
    }

    // --- 3. Tokenizer Class ---
    public static class Tokenizer {
        private String input;
        private int position;
        private List<Token> tokens;

        // Regex patterns for different token types
        private static final Pattern NUMBER_PATTERN = Pattern.compile("^\\d+(\\.\\d+)?");
        private static final Pattern FUNCTION_PATTERN = Pattern.compile("^(sqrt|sin|cos|log)"); // Extend as needed

        public Tokenizer(String input) {
            this.input = input.replaceAll("\\s+", ""); // Remove all whitespace
            this.position = 0;
            this.tokens = new ArrayList<>();
        }

        public List<Token> tokenize() {
            while (position < input.length()) {
                char currentChar = input.charAt(position);

                if (Character.isDigit(currentChar)) {
                    tokens.add(matchNumber());
                } else if (Character.isLetter(currentChar)) {
                    tokens.add(matchFunctionOrVariable()); // Assuming only functions for now
                } else {
                    switch (currentChar) {
                        case '+': tokens.add(new Token(TokenType.PLUS)); position++; break;
                        case '-': tokens.add(new Token(TokenType.MINUS)); position++; break;
                        case '*': tokens.add(new Token(TokenType.MULTIPLY)); position++; break;
                        case '/': tokens.add(new Token(TokenType.DIVIDE)); position++; break;
                        case '(': tokens.add(new Token(TokenType.LPAREN)); position++; break;
                        case ')': tokens.add(new Token(TokenType.RPAREN)); position++; break;
                        default:
                            throw new IllegalArgumentException("Unknown character: " + currentChar + " at position " + position);
                    }
                }
            }
            tokens.add(new Token(TokenType.EOF)); // End of expression marker
            return tokens;
        }

        private Token matchNumber() {
            Matcher matcher = NUMBER_PATTERN.matcher(input.substring(position));
            if (matcher.find()) {
                String numStr = matcher.group();
                position += numStr.length();
                return new Token(TokenType.NUMBER, numStr);
            }
            throw new IllegalStateException("Expected number but found none at " + position);
        }

        private Token matchFunctionOrVariable() {
            Matcher matcher = FUNCTION_PATTERN.matcher(input.substring(position));
            if (matcher.find()) {
                String funcName = matcher.group();
                position += funcName.length();
                return new Token(TokenType.FUNCTION, funcName);
            }
            throw new IllegalArgumentException("Unknown function or identifier at position " + position);
        }
    }

    // --- 4. Expression Interface (Interpreter Interface) ---
    public interface Expression {
        double evaluate();
    }

    // --- 5. NumberExpression (Terminal Expression) ---
    public static class NumberExpression implements Expression {
        private double value;

        public NumberExpression(double value) {
            this.value = value;
        }

        @Override
        public double evaluate() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }
    }

    // --- 6. Operator Enum ---
    public enum Operator {
        ADD(1, true),
        SUBTRACT(1, true),
        MULTIPLY(2, true),
        DIVIDE(2, true);

        public final int precedence;
        public final boolean isLeftAssociative;

        Operator(int precedence, boolean isLeftAssociative) {
            this.precedence = precedence;
            this.isLeftAssociative = isLeftAssociative;
        }

        public double apply(double left, double right) {
            switch (this) {
                case ADD: return left + right;
                case SUBTRACT: return left - right;
                case MULTIPLY: return left * right;
                case DIVIDE:
                    if (right == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    return left / right;
                default:
                    throw new UnsupportedOperationException("Unknown operator: " + this);
            }
        }

        public static Operator fromTokenType(TokenType type) {
            switch (type) {
                case PLUS: return ADD;
                case MINUS: return SUBTRACT;
                case MULTIPLY: return MULTIPLY;
                case DIVIDE: return DIVIDE;
                default: return null; // Not an operator token type
            }
        }
    }

    // --- 7. BinaryOperatorExpression (Non-Terminal Expression) ---
    public static class BinaryOperatorExpression implements Expression {
        private Expression left;
        private Expression right;
        private Operator operator;

        public BinaryOperatorExpression(Expression left, Expression right, Operator operator) {
            this.left = left;
            this.right = right;
            this.operator = operator;
        }

        @Override
        public double evaluate() {
            double leftValue = left.evaluate();
            double rightValue = right.evaluate();
            return operator.apply(leftValue, rightValue);
        }

        @Override
        public String toString() {
            return "(" + left.toString() + " " + operator.name() + " " + right.toString() + ")";
        }
    }

    // --- 8. FunctionExpression (Non-Terminal Expression) ---
    public static class FunctionExpression implements Expression {
        private String functionName;
        private List<Expression> arguments; // For simplicity, assume one argument for now

        public FunctionExpression(String functionName, List<Expression> arguments) {
            this.functionName = functionName;
            this.arguments = arguments;
            if (arguments.size() != 1) {
                throw new IllegalArgumentException("Function '" + functionName + "' expects exactly one argument.");
            }
        }

        @Override
        public double evaluate() {
            double argValue = arguments.get(0).evaluate();
            switch (functionName.toLowerCase()) {
                case "sqrt":
                    if (argValue < 0) {
                        throw new ArithmeticException("Cannot calculate square root of a negative number.");
                    }
                    return Math.sqrt(argValue);
                case "sin":
                    return Math.sin(argValue);
                case "cos":
                    return Math.cos(argValue);
                case "log":
                    if (argValue <= 0) {
                        throw new ArithmeticException("Cannot calculate logarithm of a non-positive number.");
                    }
                    return Math.log(argValue); // Natural logarithm
                default:
                    throw new UnsupportedOperationException("Unknown function: " + functionName);
            }
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder(functionName).append("(");
            for (int i = 0; i < arguments.size(); i++) {
                sb.append(arguments.get(i).toString());
                if (i < arguments.size() - 1) {
                    sb.append(", ");
                }
            }
            sb.append(")");
            return sb.toString();
        }
    }

    // --- 9. Parser Class (The Client that builds the AST) ---
    public static class Parser {
        private List<Token> tokens;
        private int currentTokenIndex;

        public Parser(List<Token> tokens) {
            this.tokens = tokens;
            this.currentTokenIndex = 0;
        }

        private Token currentToken() {
            if (currentTokenIndex < tokens.size()) {
                return tokens.get(currentTokenIndex);
            }
            return new Token(TokenType.EOF); // Return EOF if out of bounds
        }

        private Token consume() {
            if (currentTokenIndex < tokens.size()) {
                return tokens.get(currentTokenIndex++);
            }
            throw new IllegalStateException("Unexpected end of tokens");
        }

        private void expect(TokenType type) {
            if (currentToken().type != type) {
                throw new IllegalArgumentException("Expected " + type + " but got " + currentToken().type);
            }
            consume();
        }

        // Main parsing method - starts parsing an expression
        public Expression parse() {
            Expression expr = parseExpression(0); // Start with lowest precedence
            if (currentToken().type != TokenType.EOF) {
                throw new IllegalArgumentException("Unexpected token after expression: " + currentToken());
            }
            return expr;
        }

        // Parses an expression respecting operator precedence (shunting-yard like)
        private Expression parseExpression(int minPrecedence) {
            Expression left = parsePrimary();

            while (true) {
                Token operatorToken = currentToken();
                Operator operator = Operator.fromTokenType(operatorToken.type);

                if (operator == null || operator.precedence < minPrecedence) {
                    break; // Operator has lower precedence, or it's not an operator
                }

                // Handle right-associativity if needed (not common for arithmetic ops)
                int nextMinPrecedence = operator.precedence;
                if (operator.isLeftAssociative) {
                    nextMinPrecedence++; // For left-associative, consume ops of equal or higher precedence
                }

                consume(); // Consume the operator token

                Expression right = parseExpression(nextMinPrecedence);
                left = new BinaryOperatorExpression(left, right, operator);
            }
            return left;
        }

        // Parses primary expressions: numbers, parenthesized expressions, functions
        private Expression parsePrimary() {
            Token token = currentToken();
            switch (token.type) {
                case NUMBER:
                    consume();
                    return new NumberExpression(Double.parseDouble(token.value));
                case LPAREN:
                    consume(); // Consume '('
                    Expression expr = parseExpression(0); // Parse inner expression
                    expect(TokenType.RPAREN); // Expect ')'
                    return expr;
                case FUNCTION:
                    consume(); // Consume function name token
                    String funcName = token.value;
                    expect(TokenType.LPAREN); // Expect '(' after the function name
                    // For simplicity, assuming single argument functions for now
                    Expression arg = parseExpression(0);
                    List<Expression> args = Arrays.asList(arg);
                    expect(TokenType.RPAREN); // Expect ')'
                    return new FunctionExpression(funcName, args);
                case MINUS: // Unary minus: special case
                    consume(); // Consume the '-'
                    // Treat unary minus as 0 - expression
                    return new BinaryOperatorExpression(new NumberExpression(0), parsePrimary(), Operator.SUBTRACT);
                default:
                    throw new IllegalArgumentException("Unexpected token: " + token + " at position " + currentTokenIndex);
            }
        }
    }

    // --- Main Method to Run the Evaluator ---
    public static void main(String[] args) {
        String[] expressions = {
                "10 + 5",
                "10 - 2 + 4",
                "3 * (4 + 2)",
                "(10 - 2) * 3",
                "20 / 4 - 1",
                "2 + 3 * 4", // Precedence test
                "sqrt(16)",
                "sin(0)",
                "log(1)",
                "10 - (2 + 4)", // Parentheses test it from a problem statement
                "2 * sqrt(9) + 5",
                "-5 + 10" // Unary minus test
        };

        for (String expr : expressions) {
            try {
                System.out.println("Expression: \"" + expr + "\"");
                Tokenizer tokenizer = new Tokenizer(expr);
                List<Token> tokens = tokenizer.tokenize();
                System.out.println("Tokens: " + tokens);

                Parser parser = new Parser(tokens);
                Expression ast = parser.parse();
                System.out.println("AST (simplified): " + ast.toString());

                double result = ast.evaluate();
                System.out.println("Result: " + result);
                System.out.println("------------------------------------");
            } catch (Exception e) {
                System.err.println("Error evaluating \"" + expr + "\": " + e.getMessage());
                System.out.println("------------------------------------");
            }
        }

        // Example of a problematic expression
        try {
            System.out.println("Expression: \"10 / 0\"");
            Tokenizer tokenizer = new Tokenizer("10 / 0");
            List<Token> tokens = tokenizer.tokenize();
            Parser parser = new Parser(tokens);
            Expression ast = parser.parse();
            double result = ast.evaluate();
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.err.println("Error evaluating \"10 / 0\": " + e.getMessage());
        }

        try {
            System.out.println("Expression: \"sqrt(-4)\"");
            Tokenizer tokenizer = new Tokenizer("sqrt(-4)");
            List<Token> tokens = tokenizer.tokenize();
            Parser parser = new Parser(tokens);
            Expression ast = parser.parse();
            double result = ast.evaluate();
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.err.println("Error evaluating \"sqrt(-4)\": " + e.getMessage());
        }
    }
}