
import java.util.Scanner;

public class BinaryToDecimal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        long decimal = 0;

        boolean valid = true;

        for (int i = 0; i < binary.length(); i++) {
            char ch = binary.charAt(i);

            if (ch != '0' && ch != '1') {
                valid = false;
                break;
            }

            if (decimal > (Long.MAX_VALUE - (ch - '0')) / 2) {
                valid = false;
                break;
            }

            decimal = decimal * 2 + (ch - '0');
        }

        if (valid) {
            System.out.println("Decimal Number: " + decimal);
        } else {
            System.out.println("Invalid binary number or number too large!");
        }

        sc.close();
    }
}
