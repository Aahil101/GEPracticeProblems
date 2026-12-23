import java.util.Random;
import java.util.Scanner;

class CoinFlip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("enter the number of flips: ");
        int n = sc.nextInt();
        int heads = 0;
        int tails = 0;
        if (n <= 0) {
            System.out.println("enter the valid number");
            return;
        }
        for (int i = 0; i < n; i++) {
            double value = rand.nextDouble();
            if (value < 0.5) {
                heads++;
            } else {
                tails++;
            }
        }
        double phead = ((double) heads / n) * 100;
        double ptail = ((double) tails / n) * 100;
        System.out.println("%heads: " + phead);
        System.out.println("%tails: " + ptail);

    }
}
