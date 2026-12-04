import java.util.Scanner;
public class prog11 {

    public static void main(String[] args) {
          Scanner input = new Scanner(System.in);
        int num, original, rev = 0, digit;
        System.out.print("Enter a number: ");
        num = input.nextInt();
        original = num;
        while (num > 0) {
            digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        if (original == rev) {
            System.out.println("Palindrome number");
        } else {
            System.out.println("Not a palindrome number");
        }
        input.close();
    }
}
