import java.util.Scanner;

public class prog1 {

    public static void main(String[] args) {

        System.out.println("Enter the Sutdent Name");
        Scanner input1 = new Scanner(System.in);
        String Studentname = input1.next();

        System.out.println("Enter the marks in the programming fundamentals:");
        Scanner input2 = new Scanner(System.in);
        int num1 = input2.nextInt();

        System.out.println("Enter the marks in the Object Oriented Programming subject: ");
        Scanner input3 = new Scanner(System.in);
        int num2 = input3.nextInt();

        System.out.println("Enter the marks in the Data Structure:");
        Scanner input4 = new Scanner(System.in);
        int num3 = input4.nextInt();

        System.out.println("Enter the percentage:");
        Scanner input5 = new Scanner(System.in);
        int Attendancepercentage = input5.nextInt();

        int totalmarks = num1 + num2 + num3;
        System.out.println("The marks you get are: " + totalmarks);
        float percentage = totalmarks / 300f * 100;
        System.out.println("Percentage " + percentage);

        if (num1 > 40 && num2 > 40 && num3 > 40) {
            System.out.println("The student is passed");

        } else {
            System.out.println("Student is Fail");
        }

        if (percentage >= 80) {
            System.out.println("Your Grade is A");
        } else if (percentage > 70 && percentage < 80) {
            System.out.println(" Your Grade is B");
        } else if (percentage > 60 && percentage < 69) {
            System.out.println("Your Grade is C");
        } else if (percentage > 50 && percentage < 60) {
            System.out.println(" Your Grade is D");
        } else if (percentage < 50) {
            System.out.println(" Your Grade is F");
        }

        if (Attendancepercentage < 75) {
            System.out.println("Warning !!! your percentage is below average ");
        }
        if (percentage >= 80 && Attendancepercentage >= 95) {
            System.out.println(" You got the Full Scholarship");
        } else if (percentage >= 70 && Attendancepercentage >= 85) {
            System.out.println(" YOu got the Half Scholarship");
        } else {
            System.out.println("No Scholarship Available!1");
        }

    }
}
