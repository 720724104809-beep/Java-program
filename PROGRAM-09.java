import java.util.Scanner;

public class PalindromePrime {

    static boolean isPrime(int num) {
        if (num < 2) return false;

        for (int i = 2; i <= num / i; i++) {
            if (num % i == 0) return false;
        }

        return true;
    }

    static boolean isPalindrome(int num) {
        int original = num;
        int reverse = 0;

        while (num > 0) {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        }

        return original == reverse;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        System.out.println("Palindrome Prime Numbers:");

        for (int i = Math.max(2, start); i <= end; i++) {
            if (isPrime(i) && isPalindrome(i)) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
