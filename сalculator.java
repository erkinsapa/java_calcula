import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    private static Map<String, BigInteger> argument = new HashMap();

    public Main() {
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        intro();

        while(true) {
            System.out.print("> ");
            String input = scanner.nextLine();
            if (input.equals("Выключить")) {
                scanner.close();
                return;
            }

            try {
                System.out.println("Результат:");
                stringSplit(input);
                System.out.println("Ваше новое выражение:");
            } catch (Exception Error) {
                System.out.println("Ошибка: " + Error.getMessage());
            }
        }
    }

    private static void intro() {
        System.out.println("Добро пожаловать это калькулятор.");
        System.out.println("By Сапарбеков Эркин ББ2403");
        System.out.println("Сейчаст программа поддерживает постфиксную запись");
        System.out.println("Для отключения калькулятора напишите 'Выключить'");
    }

    private static void stringSplit(String input) throws Exception {
        String[] strings = input.split("\\s+");
        if (strings.length >= 3 && strings[1].equals("=")) {
            String argumentName = strings[0];
            if (!argumentName.matches("[a-zA-Z][a-zA-Z0-9]*")) {
                throw new Exception("Неправильнный ввод переменной " + argumentName);
            }

            BigInteger value = valueСountPostfix(strings, 2);
            argument.put(argumentName, value);
            System.out.println(value);
        } else {
            BigInteger result = valueСountPostfix(strings, 0);
            System.out.println(result);
        }

    }

    private static BigInteger valueСountPostfix(String[] strings, int start) throws Exception {
        Stack<BigInteger> stack = new Stack();

        for(int i = start; i < strings.length; ++i) {
            String string = strings[i];
            if (string.matches("\\d+")) {
                BigInteger number = new BigInteger(string);
                stack.push(number);
            } else if (string.matches("[a-zA-Z][a-zA-Z0-9]*")) {
                stack.push((BigInteger)argument.computeIfAbsent(string, (k) -> BigInteger.ZERO));
            } else if (string.equals("+")) {
                if (stack.size() < 2) {
                    throw new Exception("Неизвестный аргумент #" + (i + 1) + "(" + string + ") for '+'");
                }

                BigInteger firstNumber = (BigInteger)stack.pop();
                BigInteger secondNumber = (BigInteger)stack.pop();
                BigInteger result = firstNumber.add(secondNumber);
                stack.push(result);
            } else if (string.equals("-")) {
                if (stack.size() < 2) {
                    throw new Exception("Неизвестный аргумент №" + (i + 1) + "(" + string + ") for '-'");
                }

                BigInteger secondNumber = (BigInteger)stack.pop();
                BigInteger firstNumber = (BigInteger)stack.pop();
                BigInteger result = firstNumber.subtract(secondNumber);
                stack.push(result);
            } else if (string.equals("*")) {
                if (stack.size() < 2) {
                    throw new Exception("Неизвестный аргумент #" + (i + 1) + "(" + string + ") for '*'");
                }

                BigInteger secondNumber = (BigInteger)stack.pop();
                BigInteger firstNumber = (BigInteger)stack.pop();
                BigInteger result = firstNumber.multiply(secondNumber);
                stack.push(result);
            } else {
                if (!string.equals("/")) {
                    throw new Exception("Неизвестный действие #" + (i + 1) + "(" + string + ")");
                }

                if (stack.size() < 2) {
                    throw new Exception("Неизвестный аргумент #" + (i + 1) + "(" + string + ") for '/'");
                }

                BigInteger secondNumber = (BigInteger)stack.pop();
                BigInteger firstNumber = (BigInteger)stack.pop();
                if (secondNumber.equals(BigInteger.ZERO)) {
                    throw new Exception("Делить на 0 нельзя ваш ноль # (" + (i + 1) + ")");
                }

                BigInteger result = firstNumber.divide(secondNumber);
                stack.push(result);
            }
        }

        if (stack.size() != 1) {
            throw new Exception("Требуется ввести действие");
        } else {
            return (BigInteger)stack.pop();
        }
    }
}
