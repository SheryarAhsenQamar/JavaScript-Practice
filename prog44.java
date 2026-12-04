import java.util.Scanner;

public class prog44 {

    public static void main(String[] args) {
        System.out.println("Enter the first Number:");
        Scanner input = new Scanner(System.in);
        int Num1 = input.nextInt();
        System.out.println("Enter the second Number:");
        int Num2 = input.nextInt();
        System.out.println("Before swaping");
        System.out.println(" a ="+Num1);
        System.out.println(" b = "+Num2);
        
        int c = Num1;
         Num1 = Num2;
         Num2 = c;
        
        System.out.println("After Swaping");
        
        System.out.println("a ="+Num1);
        System.out.println("b ="+Num2);
        
    }
}
