/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog13 {

    public static void main(String[] args) {
     System.out.println("Enter First Number : ");
        Scanner input = new Scanner(System.in);
        int FirstNum = input.nextInt();
        
        System.out.println("Enter Second Number : ");
        int SecondNum = input.nextInt();
        
        System.out.println("Enter Third Number : ");
        int ThirdNum = input.nextInt();
        
        if (FirstNum > SecondNum && FirstNum > ThirdNum){
        
        System.out.println("First Number : "+FirstNum+ " -> is the Largest of All");
        
        }
        else if (SecondNum > FirstNum && SecondNum > ThirdNum){
        
        System.out.println("Second Number : "+SecondNum+ " -> is the Largest of All");
        
        }
        else {
                    System.out.println("Third Number : "+ThirdNum+ " -> is the Largest of All");    
        }   
    }
}

    
