/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog26 {

    public static void main(String[] args) {
                
        System.out.println("Enter a Number : ");
        Scanner input = new Scanner(System.in);
        long Number = input.nextLong();
        
        if (Number >= 100000 && Number <= 999999){
            
            System.out.println("It is a 6 digit Number");
            
        }
        
        else {
        
        System.out.println("It is not a 6 digit Number");
        
        }
    }
}

