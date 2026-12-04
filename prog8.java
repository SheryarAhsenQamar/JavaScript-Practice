import java.util.Scanner;

public class prog8 {

    public static void main(String[] args) {
 Scanner input = new Scanner(System.in);
        int n, sum = 0;
        System.out.print("Enter n: ");
        n = input.nextInt();
        for (int i = 1; i <= n; i++) {
            sum = sum + (i * i);
        }
        System.out.println("Sum of squares = " + sum);
        input.close();
    }
}
