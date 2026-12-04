/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog23 {

    public static void main(String[] args) {
               System.out.println("Enter Year : ");
        Scanner input = new Scanner(System.in);
        int year = input.nextInt();
        
        if (year % 4 == 0){
            
            System.out.println(+year+ " is a Leap Year");
            
        }
        
        else {
        
            System.out.println(+year+ " is not a Leap Year");
        
        }
    }
}

    
