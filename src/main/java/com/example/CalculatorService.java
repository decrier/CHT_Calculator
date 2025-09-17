package com.example;

public class CalculatorService {

    public enum Operation {
        ADD("+"),
        SUB("-"),
        MUL("*"),
        DIV("/"),
        POW("^"),
        MOD("%"),
        ;

        private final String symbol;

        Operation(String s) {
            this.symbol = s;
        }

        public static boolean isBinary(String s) {
            return switch (s) {
                case "+", "-", "*", "/", "^", "%" -> true;
                default -> false;
            };
        }

        public static Operation from(String s) {
            return switch (s) {
                case "+" -> ADD;
                case "-" -> SUB;
                case "*" -> MUL;
                case "/" -> DIV;
                case "^" -> POW;
                case "%" -> MOD;
                default -> throw new IllegalArgumentException("Unknown operation" + s);
            };
        }
    }

    public double calculate(double a, double b, String op) {
        return switch (Operation.from(op)) {
            case ADD -> a + b;
            case SUB -> a - b;
            case MUL -> a * b;
            case DIV -> {
                if (b == 0) throw new ArithmeticException("Division by zero");
                yield a / b;
            }
            case POW -> Math.pow(a, b);
            case MOD -> {
                if (b == 0) throw new ArithmeticException("Division by zero");
                yield a % b;
            }
        };
    }

}
