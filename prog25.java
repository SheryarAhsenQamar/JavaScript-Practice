/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog25 {

    public static void main(String[] args) {
                System.out.println("Enter a Character : ");
        Scanner input =new Scanner(System.in);
        char ch = input.next().charAt(0);
        
        if (ch >= 'A' && ch <= 'Z'){
        
        System.out.println(" Upper Case Character");
            
        }
        else if (ch >= 'a' && ch <= 'z'){
        
        System.out.println(" Lower Case Character");
            
        }
        else if (ch >= '0' && ch <= '9'){
        
        System.out.println("You Entered a Digit ");
        
        }
        else {
        
        System.out.println("You Entered Other Character");
        }
    }
}

