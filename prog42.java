import java.util.Scanner;

public class prog42 {

    public static void main(String[] args) {
        
        System.out.println("Enter the Radius:");
        
        Scanner input = new Scanner(System.in);
        
        int radius = input.nextInt();
        
        double area = Math.PI *radius*radius;
        
        System.out.println("The Area of the Circle is "+area);
        
        double diameter = 2 * radius;
        
        System.out.println("The diameter of the Cicle is "+diameter);
        
        
        double circum = 2 * Math.PI * radius;
        
        System.out.println("The cicumference of the Cicle is"+circum);
    }
}
