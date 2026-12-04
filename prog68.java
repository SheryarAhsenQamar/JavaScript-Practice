/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog68 {

    public static void main(String[] args) {
   System.out.println("Enter the first Number:");
        Scanner input = new Scanner( System.in );
        int num1 =input.nextInt();
        
         System.out.println("Enter second  Number:");
           int num2 =input.nextInt();
            
           int div = num1 / num2;
           System.out.println("The division of the two number is:"+div);
            //  here in the above div we just print the result in the interger type.
          float div2 = (float)num1 /num2;
          System.out.println ("The division in the float type is:"+div2);
          // here we use float with the num1 to print the result in the float type by using typecasting
    }
}
