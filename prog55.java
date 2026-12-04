import java.util.Scanner;
public class prog55 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the chracter .");
        char ch = input.next().charAt (0);
        if ( ch >= 'A'&& ch <= 'Z' ){
            System.out.println("YOu entered the upper case");
        }
        else if (ch >= 'a' && ch <= 'z'){
            System.out.println("You entered the lowercase ");
            
        }
        else {System.out.println("You entered Invalid ");
        }
    }
}
