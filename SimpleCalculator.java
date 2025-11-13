package calculator;

import java.util.Scanner;

public class SimpleCalculator {

    public static double calculate(double num1, double num2, char operator) {
        double result;
        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division by zero!");
                    return 0;
                }else{
                    result = num1 / num2;
                    break;
                }
            case '%':
                result = num1 % num2;
                break;
            default:
                System.out.println("Invalid operator!");
                return 0;
        }
        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /, %): ");
        char operator = sc.next().charAt(0);

        double result = calculate(num1, num2, operator);
        System.out.println("Result = " + result);
        sc.close();
    }

}
