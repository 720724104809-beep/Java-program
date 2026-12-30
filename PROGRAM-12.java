import java.util.Scanner;

public class BinarySubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        int n = Math.max(a.length(), b.length());

        a = String.format("%" + n + "s", a).replace(' ', '0');
        b = String.format("%" + n + "s", b).replace(' ', '0');

        String complement = "";
        for (int i = 0; i < n; i++) {
            complement += (b.charAt(i) == '0') ? '1' : '0';
        }

        int carry = 1;
        String twos = "";

        for (int i = n - 1; i >= 0; i--) {
            int sum = (complement.charAt(i) - '0') + carry;
            twos = (sum % 2) + twos;
            carry = sum / 2;
        }

        int c = 0;
        String result = "";

        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0')
                    + (twos.charAt(i) - '0') + c;

            result = (sum % 2) + result;
            c = sum / 2;
        }

        System.out.println("Result = " + result);

        if (c == 1)
            System.out.println("Positive result");
        else
            System.out.println("Negative result (2's complement form)");

        sc.close();
    }
}
