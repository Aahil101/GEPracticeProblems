import java.util.Scanner;

class LeapYear {
    public static void main(String[] args) {
        System.out.println("Enter year: ");
        // check y4 digits:
        // leap year if divisible by 4
        // but not if divisible by 100
        // unless also divisible by 400
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        if (year >= 1000 && year <= 9999) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                System.out.println("Leap year");
            } else {
                System.out.println("Not a leap year");
            }

        } else {
            System.out.println("Please enter a valid 4-digit year");
        }

    }
}
