import java.util.Scanner;

class Program9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an alphabet: ");
        char ch = sc.next().charAt(0);
        char lower = Character.toLowerCase(ch);

        if (lower < 'a' || lower > 'z') {
            System.out.println(ch + " is not an alphabet");
        } else if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
            System.out.println(ch + " is a Vowel");
        } else {
            System.out.println(ch + " is a Consonant");
        }

        sc.close();
    }
}
