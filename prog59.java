import java.util.Scanner;
public class prog59 {

    public static void main(String[] args) {
        System.out.println("Enter your pay");
        Scanner input= new Scanner(System.in);
        int pay = input.nextInt();
        System.out.println("Enter your Working Experience:");
        int experience = input.nextInt();
        if(pay > 2000){
            if(experience >= 3){
                System.out.println("You are eligible for this job ");
            }
            else{
                System.out.println("your working experience not match to our requirements Thanku!");
                
            }
           
        }
        else{
            System.out.println("Your pay is too much low");
        }
    }
}
