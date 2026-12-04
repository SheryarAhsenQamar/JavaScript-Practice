/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;
public class prog18 {

    public static void main(String[] args) {
                Scanner input = new Scanner(System.in);

        System.out.print("Enter obtained marks: ");
        int obtainedMarks = input.nextInt();

        System.out.print("Enter total marks: ");
        int totalMarks = input.nextInt();

        int percentage = (obtainedMarks * 100) / totalMarks;

        System.out.println("Percentage: " + percentage + "%");

        int range = percentage/5;
        
       switch (range) {

            case 20:
            case 19:
            case 18:
                System.out.println("Grade: A");
                break;

            case 17:
                System.out.println("Grade: A-");
                break;

            case 16:
                System.out.println("Grade: B+");
                break;

            case 15:
                System.out.println("Grade: B-");
                break;

            case 14:
                System.out.println("Grade: C+");
                break;

            case 13:
                System.out.println("Grade: C-");
                break;

            case 12:
                System.out.println("Grade: D+");
                break;

            case 11:
            case 10:
                System.out.println("Grade: D-");
                break;

            default:
                System.out.println("Grade: F");
                break;
        }
    }
}

   
