import java.util.Scanner;
public class prog32 {

    public static void main(String[] args) {
        System.out.println("Enter the Number 1:");
        Scanner input = new Scanner(System.in);
        int Num1 = input.nextInt();
        System.out.println("Enter the  Number 2:");
        int Num2 = input.nextInt();
        System.out.println("Enter the Number 3 :");
        int Num3 = input.nextInt();
       float average = Num1+Num2+Num3/3f;
        System.out.println("The Average of these three numbers is:"+average);
    }
}
