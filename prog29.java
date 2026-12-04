import java.util.Scanner;
public class prog29 {

    public static void main(String[] args) {
        System.out.println("Enter the First Number:");
        Scanner input = new Scanner(System.in);
        int num1 = input.nextInt();
        System.out.println("Enter the Second Number:");
        int num2 = input.nextInt();
        int sum = num1+num2;
        System.out.println("The sum of Two numbers is :"+sum);
        int sub = num1-num2;
        System.out.println("The difference of the Two number is:"+sub);
        int prod = num1*num2;
        System.out.println("The product of the Two numbers is :"+prod);
        int div= num1/num2;
        System.out.println("The division of the two number is "+div);
        int reminder=num1%num2;
        System.out.println("The Reminder of the Two numbers is:"+reminder);
        int quotient=num1/num2;
        System.out.println("The Quotient of the Two numbers is "+quotient);
        
        
    }
}
