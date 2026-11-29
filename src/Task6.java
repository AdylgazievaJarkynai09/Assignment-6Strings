import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();

        for (int i=0; i<text.length(); i++) {
            char c = text.charAt(i);

            if (!Character.isDigit(c)) {
                System.out.print(c);
            }
        }
    }
}