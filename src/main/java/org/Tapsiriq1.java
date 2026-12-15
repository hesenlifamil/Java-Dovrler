import java.util.Scanner;

public class Tapsiriq1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("N ədədini daxil edin: ");
        int n = scanner.nextInt();

        int cem = 0;
        long faktorial = 1;

        for (int i = 1; i <= n; i++) {
            cem += i;
            faktorial *= i;
        }

        System.out.println("1-dən " + n + "-ə qədər ədədlərin cəmi: " + cem);
        System.out.println("1-dən " + n + "-ə qədər ədədlərin faktorialı: " + faktorial);
    }
}