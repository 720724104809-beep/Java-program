import java.util.Scanner;

public class AutomorphicNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Enter a positive number");
            sc.close();
            return;
        }

        long square = (long) num * num;
        long divisor = 1;

        int temp = num;

        do {
            divisor *= 10;
            temp /= 10;
        } while (temp > 0);

        if (square % divisor == num) {
            System.out.println(num + " is an Automorphic Number");
        } else {
            System.out.println(num + " is not an Automorphic Number");
        }

        sc.close();
    }
}

import java.util.Scanner;

public class AutomorphicNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Enter a positive number");
            sc.close();
            return;
        }

        long square = (long) num * num;
        long divisor = 1;

        int temp = num;

        do {
            divisor *= 10;
            temp /= 10;
        } while (temp > 0);

        if (square % divisor == num) {
            System.out.println(num + " is an Automorphic Number");
        } else {
            System.out.println(num + " is not an Automorphic Number");
        }

        sc.close();
    }
}
v
