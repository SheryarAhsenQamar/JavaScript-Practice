import java.util.Scanner;

public class prog37 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the obtained marks:");
        int marks = input.nextInt();

        System.out.println("Enter the total marks:");
        int total = input.nextInt();

        double percent = (marks * 100.0) / total;

        System.out.println("Percentage = " + percent + "%");

        if (percent >= 90) {
            System.out.println("Grade is A+");
        } else if (percent >= 80) {
            System.out.println("Grade is A");
        } else if (percent >= 70) {
            System.out.println("Grade is B");
        } else if (percent >= 60) {
            System.out.println("Grade is C");
        } else {
            System.out.println("Fail!");
        }

       
    }
}

