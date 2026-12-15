import java.util.Scanner;

public class Tapsiriq4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ədədi daxil edin: ");
        int eded = scanner.nextInt();

        int bolenSayi = 0;

        for (int i = 1; i <= eded; i++) {
            if (eded % i == 0) {
                bolenSayi++;
            }
        }

        if (bolenSayi == 2) {
            System.out.println(eded + " sadə ədəddir.");
        } else {
            System.out.println(eded + " sadə ədəd deyil.");
        }
    }
}
