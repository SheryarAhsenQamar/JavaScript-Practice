import java.util.Scanner;
public class prog36 {

    public static void main(String[] args) {
        System.out.println("Enter the First Number:");
        Scanner input= new Scanner(System.in);
        int a = input .nextInt();
        
        System.out.println("Enter the second Number:");
        int b = input.nextInt();
        
        int div = a / b;
        System.out.println(" The div of the two number in the int is :"+div);
        float div2 = (float) a / b;
        System.out.println("The div of the two numbers in the term of the float is :"+div2);
        
    }
}
