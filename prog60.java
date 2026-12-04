/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog60 {

    public static void main(String[] args) {

        Scanner usage = new Scanner(System.in);

        System.out.print("Enter GB of data used: ");

        double gb = usage.nextDouble();

        double remainingAfter5 = gb - 5;
        double remainingAfter10 = gb - 10;
        double bill;

        if (gb < 0) {
            System.out.println("Invalid input");
        } 
        else if (gb <= 5) {
            bill = gb * 200;
            System.out.println("Total monthly bill: Rs. " + bill);
        } 
        else if (gb <= 10) {
            bill = (5 * 200) + (remainingAfter5 * 150);
            System.out.println("Total monthly bill: Rs. " + bill);
        } 
        else {
            bill = (5 * 200) + (5 * 150) + (remainingAfter10 * 100);
            System.out.println("Total monthly bill: Rs. " + bill);
        }
    }
}
