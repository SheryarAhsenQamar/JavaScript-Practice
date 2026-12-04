/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog15 {

    public static void main(String[] args) {
                System.out.print("Enter a number: ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        int sign = Integer.compare(num, 0);

        switch (sign) {
            case 1:
                System.out.println(num + " is a positive number.");
                break;
            case -1:
                System.out.println(num + " is a negative number.");
                break;
            case 0:
                System.out.println("The number is zero.");
                break;
        }
    }
}

   
