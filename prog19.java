/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog19 {

    public static void main(String[] args) {
                System.out.println("Enter a Number : ");
        Scanner input = new Scanner(System.in);
        int Number = input.nextInt();
        
        if (Number % 2 == 0 && Number % 5 == 0){
            
            System.out.println(+Number+ " is an Even and Multiple of 5");
            
        }
        
        else {
        
        System.out.println("You Entered an invalid Number");
            
        }
        
    }
}


