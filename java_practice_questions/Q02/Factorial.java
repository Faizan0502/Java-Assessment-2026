import java.util.Scanner;
class Factorial {
    int number;
    Factorial(int n) {
        number = n;
    }
    long calculate() {
        long fact = 1;
        for (int i = 1; i <= number; i++) {
            fact *= i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else if (n > 20) {
            System.out.println("Please enter a number up to 20.");
        } else {
            Factorial obj = new Factorial(n);
            System.out.println("Factorial = " + obj.calculate());
        }
        sc.close();
    }
}
