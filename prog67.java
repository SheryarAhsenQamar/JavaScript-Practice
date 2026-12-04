/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog67 {

    public static void main(String[] args) {
           System.out.println("Enter the temperature in the Celcius:");
        Scanner Temp = new Scanner( System.in );
        int T1 =Temp.nextInt();
        
        int tempf = T1 *(9/5)+32;     // This is the formula to convert the celcius temperature to the farenheight.
        System.out.println("The temperature in the faren is :"+tempf);
        
    }
}
