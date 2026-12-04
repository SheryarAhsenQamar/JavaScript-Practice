/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/**
 *
 * @author MITS
 */ import java.util.Scanner;
public class prog64 {

    public static void main(String[] args) {
           Scanner input = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char character = input.next().charAt(0);

        int ascii = (int) character;

        System.out.println("ASCII value of " + character + " is: " + ascii);
    }
}
