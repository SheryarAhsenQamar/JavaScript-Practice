import java.util.Scanner;
public class prog34 {

    public static void main(String[] args) {
        System.out.println("Enter the the Temperature in the celcius:");
        Scanner input =new Scanner(System.in);
        double tempc = input.nextInt();
        
        double farenheight = (tempc *9.0 / 5)+ 32;
        System.out.println("The temperature int he farenheight is:"+farenheight);
    }
}
