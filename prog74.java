import java.util.Scanner;

public class prog74 {

    static Scanner input = new Scanner(System.in);

    public static double add(double num1, double num2) {
        return num1 + num2;
    }

    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }

    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }

    public static double divide(double num1, double num2) {
        return num1 / num2;
    }

    public static void main(String[] args) {

        int choice = 0;
        double num1, num2, result;

        do {
            System.out.println("\n--- Scientific Calculator ---");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Sine");
            System.out.println("6. Cosine");
            System.out.println("7. Tangent");
            System.out.println("8. Power");
            System.out.println("9. Square Root");
            System.out.println("10. Natural Logarithm");
            System.out.println("11. Base-10 Logarithm");
            System.out.println("12. Ceil");
            System.out.println("13. Floor");
            System.out.println("14. Round");
            System.out.println("15. Absolute Value");
            System.out.println("16. Minimum");
            System.out.println("17. Maximum");
            System.out.println("18. Random Number");
            System.out.println("19. Exit");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                input.next();
                continue;
            }

            choice = input.nextInt();

            if (choice < 1 || choice > 19) {
                System.out.println("Invalid menu choice.");
                continue;
            }

            if (choice == 19) {
                System.out.println("Calculator closed.");
                break;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter first number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    System.out.print("Enter second number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num2 = input.nextDouble();

                    System.out.println("Sum = " + add(num1, num2));
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    System.out.print("Enter second number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num2 = input.nextDouble();

                    System.out.println("Subtraction = " + subtract(num1, num2));
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    System.out.print("Enter second number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num2 = input.nextDouble();

                    System.out.println("Product = " + multiply(num1, num2));
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    System.out.print("Enter second number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num2 = input.nextDouble();

                    if (num2 == 0) {
                        System.out.println("Division by zero is not allowed.");
                    } else {
                        System.out.println("Division = " + divide(num1, num2));
                    }
                    break;

                case 5:
                case 6:
                case 7:
                    System.out.print("Enter angle in degrees: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();
                    double angle = Math.toRadians(num1);

                    if (choice == 5) {
                        result = Math.sin(angle);
                        System.out.println("Sine = " + result);
                    } else if (choice == 6) {
                        result = Math.cos(angle);
                        System.out.println("Cosine = " + result);
                    } else {
                        result = Math.tan(angle);
                        System.out.println("Tangent = " + result);
                    }
                    break;

                case 8:
                    System.out.print("Enter base: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    System.out.print("Enter exponent: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num2 = input.nextDouble();

                    System.out.println("Power = " + Math.pow(num1, num2));
                    break;

                case 9:
                    System.out.print("Enter number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    if (num1 < 0) {
                        System.out.println("Square root of a negative number is invalid.");
                    } else {
                        System.out.println("Square Root = " + Math.sqrt(num1));
                    }
                    break;

                case 10:
                case 11:
                    System.out.print("Enter a positive number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    if (num1 <= 0) {
                        System.out.println("Logarithm requires a positive number.");
                    } else if (choice == 10) {
                        System.out.println("Natural Log = " + Math.log(num1));
                    } else {
                        System.out.println("Base-10 Log = " + Math.log10(num1));
                    }
                    break;

                case 12:
                case 13:
                case 14:
                    System.out.print("Enter a decimal number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    if (choice == 12) {
                        System.out.println("Ceil = " + Math.ceil(num1));
                    } else if (choice == 13) {
                        System.out.println("Floor = " + Math.floor(num1));
                    } else {
                        System.out.println("Round = " + Math.round(num1));
                    }
                    break;

                case 15:
                    System.out.print("Enter number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    System.out.println("Absolute Value = " + Math.abs(num1));
                    break;

                case 16:
                case 17:
                    System.out.print("Enter first number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    System.out.print("Enter second number: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num2 = input.nextDouble();

                    if (choice == 16) {
                        System.out.println("Minimum = " + Math.min(num1, num2));
                    } else {
                        System.out.println("Maximum = " + Math.max(num1, num2));
                    }
                    break;

                case 18:
                    System.out.print("Enter minimum value: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num1 = input.nextDouble();

                    System.out.print("Enter maximum value: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid number.");
                        input.next();
                        break;
                    }
                    num2 = input.nextDouble();

                    if (num1 > num2) {
                        System.out.println("Minimum value cannot exceed maximum value.");
                    } else {
                        result = num1 + Math.random() * (num2 - num1);
                        System.out.println("Random Number = " + result);
                    }
                    break;
            }

        } while (choice != 19);

        input.close();
    }
}
