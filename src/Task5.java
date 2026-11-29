import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();


        for (int i = 0; i < text.length(); i++) {
            char c = Character.toLowerCase(text.charAt(i));
            int repeat = 0;

            for (int j = 0; j<text.length(); j++) {
                if (c == Character.toLowerCase(text.charAt(j))) {
                    repeat++;
                }
            }

                if (repeat == 1) {
                    System.out.println(text.charAt(i));
                }
        }
    }
}