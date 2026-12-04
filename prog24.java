/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog24 {

    public static void main(String[] args) {
        
         Scanner input = new Scanner(System.in);
         System.out.print("Enter value of a: ");
         double a = input.nextDouble();
         
         System.out.print("Enter value of b: ");
         double b = input.nextDouble();
 
         System.out.print("Enter value of c: ");
         double c = input.nextDouble();
         
         double d;
         
         if (a == 0) { 
             
          System.out.println("This is not a Quadratic Equation");
        }        
          else {
             
         // Calculate discriminant
          d = b * b - 4 * a * c;

         if (d > 0){
             
             //Two Different Roots
             
             double X1 = (-b + Math.sqrt(d)) / (2*a);
             double X2 = (-b - Math.sqrt(d)) / (2*a);
              System.out.println("There are Two  Real Roots");
              System.out.println(X1);
              System.out.println(X2);
              
         }
         
         else if (d == 0){
             
             //One Root
             
             Double x = -b / (2*a);
             System.out.println("There is one Real Root" +x);
             
         }
         
         else {
             
             System.out.println("There are no real Roots");
             
          }
       }
    }  
}
