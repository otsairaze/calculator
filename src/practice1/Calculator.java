package practice1;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое число");

        int x = scanner.nextInt();

        System.out.println("Введите второе число");

        int y = scanner.nextInt();

        System.out.println("Выберите арифметическое действие");

        String operator =  scanner.next();

        int result = 0;

        switch (operator) {
            case "+":
            result = x + y;
            break;

            case "-":
                result = x - y;
                        break;
                        case "*":
                            result = x * y;
                            break;
                            case "/":
                                result = x / y;
                                break;




        }

        System.out.println("result = " + result);
    }
}
