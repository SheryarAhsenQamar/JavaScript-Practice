/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog20 {

    public static void main(String[] args) {
        System.out.println("Enter a Number : ");
        Scanner input = new Scanner(System.in);
        int Number = input.nextInt();
        
        switch (Number % 8){
        
            case 0 :  
            System.out.println(+Number+ " is a multiple of 8");
            break;
            
            default :
            System.out.println(+Number+ " is not a multiple of 8");    
        }
        
    }
}

    