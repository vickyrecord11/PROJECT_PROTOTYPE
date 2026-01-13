import java.util.ArrayList;
import java.util.Scanner;

class Calculator {

    Calculator() {
        System.out.println("Calculation started");
    }

    double addition(double a, double b) {
        return a + b;
    }

    double subtraction(double a, double b) {
        return a - b;
    }

    double multiplication(double a, double b) {
        return a * b;
    }

    double division(double a, double b) {
        if (b == 0) {
            System.out.println("Invalid Input");
            return 0;
        }
        return a / b;
    }

    double modulus(double a, double b) {
        if (b == 0) {
            System.out.println("Invalid Input");
            return 0;
        }
        return a % b;
    }

    double power(double a, double b) {
        return Math.pow(a, b);
    }

    double square(double a) {
        return a * a;
    }

    double cube(double a) {
        return a * a * a;
    }

    double squareRoot(double a) {
        if (a < 0) {
            System.out.println("Invalid Input");
            return 0;
        }
        return Math.sqrt(a);
    }

    long factorial(int n) {
        if (n < 0) {
            System.out.println("Invalid Input");
            return 0;
        }

        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}

public class CalculatorApplication {

    CalculatorApplication() {
        System.out.println("CalculatorApplication Started");
    }

    public static void main(String[] args) {

        new CalculatorApplication();
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();
        ArrayList<String> history = new ArrayList<>();

        String correctUser = "Bucky11";
        int correctPin = 1111;

        System.out.print("Username : ");
        String user = sc.next();

        System.out.print("PIN : ");
        int pin = sc.nextInt();

        if (!user.equals(correctUser) || pin != correctPin) {
            System.out.println("Invalid Login!");
            sc.close();
            return;
        }

        System.out.println("Login Successfully");

        int choice;

        do {
            System.out.println("\n===== CALCULATOR MENU =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("6. Power");
            System.out.println("7. Square");
            System.out.println("8. Cube");
            System.out.println("9. Square Root");
            System.out.println("10. Factorial");
            System.out.println("11. View History");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            choice = sc.nextInt();
            double a, b, result;
            String record;

            switch (choice) {
                case 1:
                    System.out.print("Enter first number: ");
                    a = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    b = sc.nextDouble();
                    result = calc.addition(a, b);
                    record = a + " + " + b + " = " + result;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    a = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    b = sc.nextDouble();
                    result = calc.subtraction(a, b);
                    record = a + " - " + b + " = " + result;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    a = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    b = sc.nextDouble();
                    result = calc.multiplication(a, b);
                    record = a + " * " + b + " = " + result;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 4:
                    System.out.print("Enter Numerator: ");
                    a = sc.nextDouble();
                    System.out.print("Enter Denominator: ");
                    b = sc.nextDouble();
                    result = calc.division(a, b);
                    record = a + " / " + b + " = " + result;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 5:
                    System.out.print("Enter first number: ");
                    a = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    b = sc.nextDouble();
                    result = calc.modulus(a, b);
                    record = a + " % " + b + " = " + result;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 6:
                    System.out.print("Enter base: ");
                    a = sc.nextDouble();
                    System.out.print("Enter exponent: ");
                    b = sc.nextDouble();
                    result = calc.power(a, b);
                    record = a + " ^ " + b + " = " + result;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 7:
                    System.out.print("Enter number: ");
                    a = sc.nextDouble();
                    result = calc.square(a);
                    record = "Square(" + a + ") = " + result;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 8:
                    System.out.print("Enter number: ");
                    a = sc.nextDouble();
                    result = calc.cube(a);
                    record = "Cube(" + a + ") = " + result;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 9:
                    System.out.print("Enter number: ");
                    a = sc.nextDouble();
                    result = calc.squareRoot(a);
                    record = "Sqrt(" + a + ") = " + result;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 10:
                    System.out.print("Enter Integer: ");
                    int n = sc.nextInt();
                    long fact = calc.factorial(n);
                    record = "Factorial(" + n + ") = " + fact;
                    history.add(record);
                    System.out.println(record);
                    break;

                case 11:
                    System.out.println("\n--- Calculation History ---");
                    if (history.isEmpty()) {
                        System.out.println("No history available");
                    } else {
                        for (String h : history) {
                            System.out.println(h);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Calculator Closed.");
                    break;

                default:
                    System.out.println("Invalid option");
            }

        } while (choice != 0);

        sc.close();
    }

}
