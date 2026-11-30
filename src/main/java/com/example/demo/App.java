package com.example.demo;

public final class App {

    private final Calculator calculator = new Calculator();

    public static void main(String[] args) {
        App app = new App();
        app.evaluate(10, "+", 10);
    }

    String evaluate(int left, String operation, int right) {
        switch (operation) {
            case "+":
                return String.valueOf(calculator.add(left, right));
            case "-":
                return String.valueOf(calculator.subtract(left, right));
            case "*":
                return String.valueOf(calculator.multiply(left, right));
            case "/":
                return String.valueOf(calculator.divide(left, right));
            default:
                throw new IllegalArgumentException("Unsupported operation: " + operation);
        }
    }
}
