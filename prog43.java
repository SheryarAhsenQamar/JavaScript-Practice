import java.util.Scanner;
public class prog43 {

    public static void main(String[] args) {
        Scanner input = new Scanner ( System.in);
        System.out.println("Enter the Number");
        int num = input.nextInt();
        switch(num % 8){
            case 0:
                System.out.println("The number is the multiple of the Eight.");
                break;
                
                
            default:
                System.out.println("Invalid No ");
        }
    }
}
