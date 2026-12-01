package BlockFive;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class CalculatorPolsk {

    public static void Calculator(Scanner scanner) {
        Deque<Double> stack = new ArrayDeque<>();
        System.out.println("Введите выражение в обратной польской записи (через пробел):");
        System.out.println("Пример: 3 4 + (это 3+4) или 5 1 2 + 4 * + 3 -");
        String expression = scanner.nextLine().trim();
        String[] notations = expression.split("\\s+");
        for (String notation : notations) {
            if (isNumber(notation)) {
                stack.push(Double.parseDouble(notation));
            } 
            else if (isOperator(notation)) {
                if (stack.size() < 2) {
                    System.out.println("Ошибка: недостаточно чисел для операции " + notation);
                    return;
                }
                double b = stack.pop(); 
                double a = stack.pop(); 
                double result = 0;
                switch (notation) {
                    case "+": result = a + b; break;
                    case "-": result = a - b; break;
                    case "*": result = a * b; break;
                    case "/":
                        if (b == 0) {
                            System.out.println("Ошибка: делить на ноль нельзя это калькулятор же.");
                            return;
                        }
                        result = a / b;
                        break;
                }
                stack.push(result);
            } 
            else {
                System.out.println("Ошибка: неизвестный символ \"" + notation + "\"");
                return;
            }
        }
        if (stack.size() != 1) {
            System.out.println("Ошибка: некорректное выражение (лишние числа)");
        } else {
            System.out.println("Результат: " + stack.pop());
        }
    }
    private static boolean isNumber(String s) {
        try {
            Double.parseDouble(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    private static boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator(scanner);
        scanner.close();
    }
}