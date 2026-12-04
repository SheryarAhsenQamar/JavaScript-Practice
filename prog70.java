/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog70 {

    public static void main(String[] args) {
       System.out.println("Enter the Length of the Rectangle:");
        Scanner input = new Scanner( System.in );
        int length =input.nextInt();
        
         System.out.println("Enter  the width of the Rectangle :");
           int width =input.nextInt();
           
         float area = length * width;  // This Is the formula for to find the area of the rectangle
         System.out.println("The area of the Rectangle is:"+area);
         
         int  perimeter = 2 * (length + width);        // This is the formula to find the perimeter of the rectangle
          System.out.println("The perimeter of the Rectangle is:"+perimeter);
    }
}
