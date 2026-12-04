import java.util.Scanner;
public class prog9 {

    public static void main(String[] args) {
          Scanner input = new Scanner(System.in);
        int num, count = 0;
        System.out.print("Enter a number: ");
        num = input.nextInt();
        do {
            num = num / 10;
            count++;
        } while (num != 0);
        System.out.println("Number of digits = " + count);
        input.close();
    }
}
