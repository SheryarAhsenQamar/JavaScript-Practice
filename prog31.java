import java.util.Scanner;
public class prog31 {

    public static void main(String[] args) {
        System.out.println("Enter the Number:");
        Scanner input = new Scanner(System.in);
        int Num1 = input .nextInt();
        if(Num1 % 2 == 0){
            System.out.println(" The Number is Even .");
        }
        else{
            System.out.println("The Number is Odd .");
        }
    }
}
