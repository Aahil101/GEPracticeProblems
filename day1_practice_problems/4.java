import java.util.Scanner;

class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        double sum = 0;
        if (n != 0) {
            for (int i = 1; i <= n; i++) {
                sum += 1.0 / i;
            }
        }
        System.out.println("Nth hormonica: " + sum);

    }
}
