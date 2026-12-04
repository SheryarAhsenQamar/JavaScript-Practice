import java.util.Scanner;

public class prog41 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the Number:");
        int num = input.nextInt();

        if (num % 2 == 0 && num % 5 == 0) {
            System.out.println("The number is Even and also a Multiple of Five.");
        } else {
            System.out.println("The number does not satisfy both conditions.");
        }

    
    }
}
