import java.util.Scanner;
public class prog53 {

    public static void main(String[] args){
        System.out.println("Enter the first Number:");
        Scanner input = new Scanner( System.in );
        int num1 =input.nextInt();//here input is the name not any specil 
        
         System.out.println("Enter second  Number:");
           int num2 =input.nextInt();
            
           int sum = num1 + num2;
           System.out.println("The sum of the two number is:"+sum);
        
         int sub = num1 - num2;
           System.out.println("The subtraction of the two number is:"+sub);
        
         int product = num1 * num2;
           System.out.println("The product of the two number is:"+product);
        
         int div = num1 / num2;
           System.out.println("The division  of the two number is:"+div);
        
        
         int rem = num1 % num2;
           System.out.println("The reminder of the two number is:"+rem);
        
    }
}

