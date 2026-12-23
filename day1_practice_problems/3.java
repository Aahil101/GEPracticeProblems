import java.util.Scanner;

class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N (0 to 30): ");
        int n = sc.nextInt();

        if (n < 0 || n >= 31) {
            System.out.println("N must be between 0 and 30.");
            sc.close();
            return;
        }

        for (int i = 0; i <= n; i++) {
            int power = 1 << i;
            System.out.println("2^" + i + " = " + power);
        }

        sc.close();
    }
}