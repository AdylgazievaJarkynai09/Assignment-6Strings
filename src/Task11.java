import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();
        String[] words = text.split(" ");
        String result = "";

        for (int i=0; i<words.length; i++) {
            String first = words[i].substring(0, 1).toUpperCase();
            String last = words[i].substring(1);

            result += first + last + " ";
        }

        System.out.println(result);


    }
}
