import java.util.Scanner;

public class Tapsiriq3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Tam ədəd daxil edin: ");
        int eded = scanner.nextInt();

        int muveqqeti = eded;
        int reqemlerinCemi = 0;
        int tersEded = 0;

        while (muveqqeti != 0) {
            int sonReqem = muveqqeti % 10;
            reqemlerinCemi += sonReqem;
            tersEded = tersEded * 10 + sonReqem;
            muveqqeti /= 10;
        }

        System.out.println("Rəqəmlərin cəmi: " + reqemlerinCemi);
        System.out.println("Tərsinə çevrilmiş ədəd: " + tersEded);
    }
}
