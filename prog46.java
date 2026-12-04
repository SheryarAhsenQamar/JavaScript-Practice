import java.util.Scanner;
public class prog46 {

    public static void main(String[] args) {
        System.out.println("Enter the chracter :");
        Scanner input = new Scanner (System.in);
        char chracter = input.next().charAt(0);
         int ascii = (int) chracter;
         System.out.println("The ASCII value of "+chracter+"is :"+ascii);
    }
}
