import java.util.Scanner;

public class prog61 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Initialize variables
        byte b = 0;
        short s = 0;
        int i = 0;
        long l = 0;
        float f = 0.0f;
        double d = 0.0;
        char c = ' ';
        boolean bool = false;

        // Take values from user
        System.out.print("Enter byte value: ");
        b = input.nextByte();

        System.out.print("Enter short value: ");
        s = input.nextShort();

        System.out.print("Enter int value: ");
        i = input.nextInt();

        System.out.print("Enter long value: ");
        l = input.nextLong();

        System.out.print("Enter float value: ");
        f = input.nextFloat();

        System.out.print("Enter double value: ");
        d = input.nextDouble();

        System.out.print("Enter character: ");
        c = input.next().charAt(0);

        System.out.print("Enter boolean value (true/false): ");
        bool = input.nextBoolean();

        // Display values
        System.out.println("\nEntered Values:");
        System.out.println("Byte: " + b);
        System.out.println("Short: " + s);
        System.out.println("Int: " + i);
        System.out.println("Long: " + l);
        System.out.println("Float: " + f);
        System.out.println("Double: " + d);
        System.out.println("Char: " + c);
        System.out.println("Boolean: " + bool);

        input.close();
    }
}
