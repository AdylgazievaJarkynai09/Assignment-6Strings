import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();

        String result = new StringBuilder(text).reverse().toString();

        System.out.println(result);
    }
}