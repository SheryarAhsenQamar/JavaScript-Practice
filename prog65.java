/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog65 {

    public static void main(String[] args) {
        System.out.println("Enter the first Number:");
        Scanner input = new Scanner( System.in );
        int a =input.nextInt();
        
         System.out.println("Enter  the second  Number:");
           int e =input.nextInt();
           
         System.out.println("Enter  the third  Number:");
           int i =input.nextInt();
            
           float average = a+e+i/3f;
           
             System.out.println("The Average of the three numbers are:"+average);
             
             
    }
}
