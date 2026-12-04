public class prog3 {

    public static void main(String[] args) {
        char x = 'A';

        for (int a = 1; a <= 5; a++) {
            for (int b = 1; b <= 5 - a; b++) {
                System.out.print(" ");
            }

            for (int c = 1; c <= 2 * a - 1; c++) {
                System.out.print(x);
            }

            System.out.println();
            x++;
        }
    }
}
    
