/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog17 {

    public static void main(String[] args) {
      System.out.println("Enter Your Marks : ");
        Scanner input = new Scanner(System.in);
        int marks = input.nextInt();
        
        if (marks >= 90){
                System.out.println("GRADE IS A");
        }
                else if (marks >= 80 && marks < 90){
                System.out.println("GRADE IS B");
        }
                else if (marks >= 70 && marks < 80){
                System.out.println("GRADE IS C");
        }
                else if (marks >= 60 && marks < 70){
                System.out.println("GRADE IS D");
        }
                else if (marks >= 50 && marks < 60){
                System.out.println("GRADE IS E");
         }
        else if (marks >= 0 && marks < 50) {
                System.out.println("GRADE IS F");
           }
      }
}


