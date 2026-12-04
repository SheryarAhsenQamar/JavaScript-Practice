import java.util.Scanner;

public class prog75 {

    static Scanner input = new Scanner(System.in);

    static String[] names = new String[3];
    static String[] usernames = new String[3];
    static String[] emails = new String[3];
    static String[] passwords = new String[3];

    static int total = 0;
    
    public static boolean validUsername(String username) {
        return username.length() >= 5 && !username.contains(" ");
    }

    public static boolean validEmail(String email) {
        int at = email.indexOf("@");
        int dot = email.indexOf(".", at + 1);

        return at > 0 && dot > at + 1 && dot < email.length() - 1;
    }

    public static boolean validPassword(String password) {
        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        boolean special = false;
   
        for (int i = 0; i < password.length(); i++) {
            char letter = password.charAt(i);

            if (Character.isUpperCase(letter)) {
                upper = true;
            } else if (Character.isLowerCase(letter)) {
                lower = true;
            } else if (Character.isDigit(letter)) {
                digit = true;
            } else {
                special = true;
            }
        }

        return password.length() >= 8
                && upper && lower && digit && special;
    }

    public static int findUser(String username) {
        for (int i = 0; i < total; i++) {
            if (usernames[i].equals(username)) {
                return i;
            }
        }
        return -1;
    }

    public static void register() {

        if (total == 3) {
            System.out.println("Registration limit reached. Only 3 users are allowed.");
            return;
        }

        System.out.print("Enter full name: ");
        String name = input.nextLine();

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter email: ");
        String email = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        if (name.isEmpty() || username.isEmpty()
                || email.isEmpty() || password.isEmpty()) {
            System.out.println("No field can be left empty.");
            return;
        }

        if (!validUsername(username)) {
            System.out.println("Username must have at least 5 characters and no spaces.");
            return;
        }

        if (!validEmail(email)) {
            System.out.println("Invalid email address.");
            return;
        }

        if (!validPassword(password)) {
            System.out.println("Password must have at least 8 characters, an uppercase letter, a lowercase letter, a digit and a special character.");
            return;
        }

        if (findUser(username) != -1) {
            System.out.println("Username already registered. Choose another username.");
            return;
        }

        names[total] = name;
        usernames[total] = username;
        emails[total] = email;
        passwords[total] = password;

        total++;

        System.out.println("Registration successful.");
    }

    public static void login() {

        if (total == 0) {
            System.out.println("No registered users. Register first.");
            return;
        }

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        int user = findUser(username);

        if (user != -1 && passwords[user].equals(password)) {
            System.out.println("Login successful. Welcome, " + names[user] + "!");
        } else {
            System.out.println("Invalid username or password. Please try again.");
        }
    }

    public static void main(String[] args) {

      int choice = 0;

        do {
            System.out.println("\n--- User Registration and Login ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                input.nextLine();
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    register();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    System.out.println("Program closed.");
                    break;

                default:
                    System.out.println("Invalid menu choice.");
            }

        } while (choice != 3);

        input.close();
    }
}