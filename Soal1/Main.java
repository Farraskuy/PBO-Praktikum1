
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int inputLength = scanner.nextInt();
        scanner.nextLine();

        String inputs[] = new String[inputLength];

        for (int i = 0; i < inputLength; i++) {
            inputs[i] = scanner.nextLine();
        }

        for (String input : inputs) {
            String message = input + " can be fitted in:\n";
            try {
                long cast = Long.parseLong(input);
                if (cast >= Byte.MIN_VALUE && cast <= Byte.MAX_VALUE) {
                    message += "* Byte\n";
                }
                if (cast >= Short.MIN_VALUE && cast <= Short.MAX_VALUE) {
                    message += "* Short\n";
                }
                if (cast >= Integer.MIN_VALUE && cast <= Integer.MAX_VALUE) {
                    message += "* Integer\n";
                }
                if (cast >= Long.MIN_VALUE && cast <= Long.MAX_VALUE) {
                    message += "* Long\n";
                }
            } catch (Exception e) {
                System.out.println(input + " N can't be fitted anywhere");
            }

            System.out.println(message);
        }

    }
}
