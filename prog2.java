public class prog2 {

    public static void main(String[] args) throws InterruptedException {
        int seconds = 0;
        while (true) {
            System.out.println(seconds + " seconds");
            seconds++;
            Thread.sleep(1000);
        }
    }
}
