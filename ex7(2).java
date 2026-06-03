import java.util.Scanner;

public class EmailLowercase {
    static String convertToLower(String email) {
        return email.toLowerCase();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.println("Stored Email: " + convertToLower(email));
    }
}