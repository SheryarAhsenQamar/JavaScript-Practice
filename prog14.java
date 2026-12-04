/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog14 {

    public static void main(String[] args) {
             
        System.out.println("Enter a Number : ");
        Scanner input = new Scanner(System.in);
        int Num = input.nextInt();
                if (Num > 0){
                System.out.println("You entered a positive Number");
        }
                else if ( Num < 0) {
            System.out.println("You entered a negative Number");
        }
        else {
                  System.out.println("You entered Zero");
        } 
    } 
}
