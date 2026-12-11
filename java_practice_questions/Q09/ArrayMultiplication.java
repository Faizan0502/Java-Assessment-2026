import java.util.Scanner;
class ArrayMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        long product = 1;
        System.out.println("Enter 5 elements:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
            product *= a[i];
        }
        System.out.println("Multiplication = " + product);
        sc.close();
    }
}
