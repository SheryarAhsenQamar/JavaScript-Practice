import java.util.Scanner;

public class prog35 {

    public static void main(String[] args) {
        System.out.println("Enter the Number :");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int sign = Integer.compare(number, 0);
        switch (sign) {
            case 1:
                System.out.println(+number + "number postive");
                break;
            case -1:
                System.out.println(+number + " number Negative");
                break;
            case 0:
                System.out.println(+number + "number zero ");
                break;
        }
    }
}
