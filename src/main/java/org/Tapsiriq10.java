import java.util.Arrays;

public class Tapsiriq10 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Əvvəl: " + Arrays.toString(numbers));

        for (int i = 0; i < numbers.length / 2; i++) {
            int tersIndex = numbers.length - 1 - i;

            int temp = numbers[i];
            numbers[i] = numbers[tersIndex];
            numbers[tersIndex] = temp;
        }

        System.out.println("Sonra: " + Arrays.toString(numbers));
    }
}
