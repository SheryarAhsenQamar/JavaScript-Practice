import java.util.Scanner;
public class prog40 {

    public static void main(String[] args) {
        System.out.println("Enter the length of the Rectangle :");
        Scanner input = new Scanner(System.in);
        int length = input.nextInt();
        System.out.println("Enter the Width of the Rectangle :");
        int width = input.nextInt();
        int area = length*width;
        System.out.println("The area of the Rectangle is :"+area);
        int peri = 2 * ( length + width);
        System.out.println("The perimeter of the Rectangle is :"+peri);
    }
}
