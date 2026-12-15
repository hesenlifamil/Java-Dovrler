public class Tapsiriq2 {
    public static void main(String[] args) {
        System.out.println("1-dən 50-yə qədər 3-ə və ya 5-ə bölünən ədədlər:");

        for (int i = 1; i <= 50; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}
