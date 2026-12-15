import java.util.Scanner;

public class Tapsiriq6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int secret = 37;
        int guess;
        int attempts = 0;

        System.out.println("Gizli ədədi tapın!");

        do {
            System.out.print("Ədəd daxil edin: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < secret) {
                System.out.println("Böyükdür");
            } else if (guess > secret) {
                System.out.println("Kiçikdir");
            } else {
                System.out.println("Təbriklər! Gizli ədədi tapdız.");
            }
        } while (guess != secret);

        System.out.println("Cəhd sayı: " + attempts);
        scanner.close();
    }
}
