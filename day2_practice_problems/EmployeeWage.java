import java.util.Random;

class EmployeeWage {
    public static void main(String[] args) {
        System.out.println("Welcome to employee wage calculator program");

        Random rand = new Random();

        int days = 0;
        int totalHours = 0;
        int totalWage = 0;

        while (days < 20 && totalHours < 100) {
            int attendance = rand.nextInt(3);
            int todayHours = 0;

            switch (attendance) {
                case 1:
                    System.out.println("Present (FULL TIME)");
                    todayHours = 8;
                    break;
                case 2:
                    System.out.println("Present (PART TIME)");
                    todayHours = 8;
                    break;
                default:
                    System.out.println("Absent");
                    break;
            }

            // Do not exceed the 100-hour monthly limit.
            int remainingHours = 100 - totalHours;
            if (todayHours > remainingHours) {
                todayHours = remainingHours;
            }

            totalHours += todayHours;
            totalWage += todayHours * 20;
            days++;

            System.out.println("Hours today: " + todayHours);
            System.out.println("Wage today: " + (todayHours * 20));
        }

        System.out.println("Days: " + days);
        System.out.println("Total hours: " + totalHours);
        System.out.println("Total wage: " + totalWage);
    }
}