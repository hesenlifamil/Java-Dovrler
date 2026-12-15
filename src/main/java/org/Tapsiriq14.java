public class Tapsiriq14 {
    public static void main(String[] args) {
        String text = "Mətndəki,böyük hərflərin,kiçik hərflərin və s. sayını tapın";

        int upper = 0;
        int lower = 0;
        int digits = 0;
        int spaces = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isUpperCase(ch)) {
                upper++;
            } else if (Character.isLowerCase(ch)) {
                lower++;
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isWhitespace(ch)) {
                spaces++;
            }
        }

        System.out.println("Böyük hərflər: " + upper);
        System.out.println("Kiçik hərflər: " + lower);
        System.out.println("Rəqəmlər: " + digits);
        System.out.println("Boşluqlar: " + spaces);
    }
}
