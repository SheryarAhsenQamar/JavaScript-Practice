import java.util.Scanner;
public class prog10 {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        int start, end;
        System.out.print("Enter starting number: ");
        start = input.nextInt();
        System.out.print("Enter ending number: ");
        end = input.nextInt();
        for (int num = start; num <= end; num++) {
            int count = 0;
            if (num > 1) {
                for (int i = 1; i <= num; i++) {
                    if (num % i == 0) {
                        count++;
                    }
                }
                if (count == 2) {
                    System.out.print(num + " ");
                }
            }
        }
        input.close();
    }
}
