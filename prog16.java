/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog16 {

    public static void main(String[] args) {
                System.out.println("Enter a Number : ");
        Scanner input = new Scanner(System.in);
        int Number = input.nextInt();
        
        if (Number > 0){
            
            System.out.println("Mod of "+Number+ " is : "+Number);
            
        }
        
        else if (Number < 0){
        
            System.out.println("Mod of "+Number+" is : "+Number*-1);
        
        }
        
        else {
            
            System.out.println("You Entered Zero");
            
        }
        
    }
}

   
