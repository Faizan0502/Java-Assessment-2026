import java.util.Scanner;
class FirstLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a five-digit number: ");
        int n = sc.nextInt();
        if (n >= 10000 && n <= 99999) {
            System.out.println("First digit = " + (n / 10000));
            System.out.println("Last digit = " + (n % 10));
        } else {
            System.out.println("Please enter exactly five digits.");
        }
        sc.close();
    }
}
