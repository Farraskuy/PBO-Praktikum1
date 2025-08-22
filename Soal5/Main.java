
import java.util.Scanner;

public class Main {

    public static String upperCaseFirstWord(String word) {
        return word.replaceFirst(String.valueOf(word.charAt(0)), String.valueOf(word.charAt(0)).toUpperCase());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String a = scanner.nextLine();
        String b = scanner.nextLine();

        a = a.toLowerCase();
        b = b.toLowerCase();

        System.out.println(a.length() + b.length());
        System.out.println(a.compareTo(b) > 0 ? "Yes" : "No");
        System.out.println(upperCaseFirstWord(a) + " " + upperCaseFirstWord(b));
    }
}
