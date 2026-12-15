public class Tapsiriq8 {
    public static void main(String[] args) {
        int[] numbers = {14, 7, 25, 8, 19, 4, 30, 11, 6, 22};

        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];
        int evenCount = 0;

        for (int num : numbers) {
            sum += num;

            if (num > max) {
                max = num;
            }
            if (num < min) {
                min = num;
            }
            if (num % 2 == 0) {
                evenCount++;
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("Cəm: " + sum);
        System.out.println("Orta: " + average);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Cüt elementlərin sayı: " + evenCount);


    }
}