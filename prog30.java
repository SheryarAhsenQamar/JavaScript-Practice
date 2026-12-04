import java.util.Scanner;
public class prog30 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number ");
        long number =input.nextLong();
        if( number >= 100000 && number <= 999999){
            System.out.println("It is the six digit number ");
        }
        else {
            System.out.println(" invalid number ");
        }
    }
}
