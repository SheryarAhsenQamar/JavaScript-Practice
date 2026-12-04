/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog21 {

    public static void main(String[] args) {
               System.out.println("Enter First Number : ");
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        
        System.out.println("Enter Second Number : ");
        int b = input.nextInt();
        
        if (a == b){
            
            System.out.println("Both Numbers are Equal");
            
        }
        
        else if(a > b){
        
            System.out.println("First Number is Greater than Second Number");
        
        }
        
        else if (a < b){
            
            System.out.println("First Number is Less than Second Number");
            
        }
    }
}

    
