public class Tapsiriq11 {
    public static void main(String[] args) {
        int[] numbers = {3, 7, 3, 9, 7, 1};

        System.out.print("Təkrarlanan elementlər: ");

        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    System.out.print(numbers[i] + ",");
                    break;
                }
            }
        }
    }
}