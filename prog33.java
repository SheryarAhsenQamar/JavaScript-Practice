import java.util.Scanner;

public class prog33 {

    public static void main(String[] args) {
        System.out.println("Enter the Number:");
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        if (a < 0) {
            System.out.println("The number is Negative .");
        } else if (a > 0) {
            System.out.println("The number is Positive .");
        }
        else{
            System.out.println("The number is Zero");
        }
    }
}
